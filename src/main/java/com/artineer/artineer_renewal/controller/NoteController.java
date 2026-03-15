package com.artineer.artineer_renewal.controller;

import com.artineer.artineer_renewal.dto.NoteDto;
import com.artineer.artineer_renewal.dto.NoticeDto;
import com.artineer.artineer_renewal.entity.IntegratedArticle;
import com.artineer.artineer_renewal.entity.Note;
import com.artineer.artineer_renewal.entity.Notice;
import com.artineer.artineer_renewal.entity.User;
import com.artineer.artineer_renewal.repository.NoteRepository;
import com.artineer.artineer_renewal.repository.UserRepository;
import com.artineer.artineer_renewal.security.CustomAuthenticationFailureHandler;
import com.artineer.artineer_renewal.service.IntegratedArticleService;
import com.artineer.artineer_renewal.service.NoteService;
import com.artineer.artineer_renewal.service.TurnstileService;
import com.artineer.artineer_renewal.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
public class NoteController {
    @Autowired
    private NoteRepository noteRepository;
    @Autowired
    private NoteService noteService;
    @Autowired
    private IntegratedArticleService integratedArticleService;
    @Autowired
    private HttpServletRequest request;
    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private TurnstileService turnstileService;

    private static final org.slf4j.Logger log = LoggerFactory.getLogger(NoteController.class);

    @GetMapping("/note")
    public String notes(Model model,
                          @RequestParam(name = "qt", required = false, defaultValue = "subject") String queryType,
                          @RequestParam(name = "q", required = false, defaultValue = "") String query,
                          @RequestParam(name = "page", required = false, defaultValue = "1") Integer page,
                          @RequestParam(name = "size", required = false, defaultValue = "10") Integer pageSize) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);

        Pageable pageable = PageRequest.of(
                page - 1,
                pageSize,
                Sort.by(Sort.Direction.DESC, "regdate"));

//        Page<IntegratedArticle> pagination = integratedArticleService.findAllArticlesByQuery(Note.class, queryType, query, pageable);
        Page<Note> pagination = switch (queryType) {
            case "name" -> noteRepository.findAllByNameContaining(query, pageable);
            case "memo" -> noteRepository.findAllByMemoContaining(query, pageable);
            default -> noteRepository.findAllBySubjectContaining(query, pageable);
        };
        //                Page<Object> pagination = noticeRepository.findAll(pageable);

        model.addAttribute("user", user);
        model.addAttribute("pageSize", pageSize);
        model.addAttribute("pagination", pagination);
        model.addAttribute("queryType", queryType);
        model.addAttribute("query", query);
        return "board/note/note";
    }

    /* 글 작성 */
    @PostMapping("/note/new")
    public String createNote(@RequestParam Map<String, String> allParams,
                             @RequestParam String pw,
                             @RequestParam String title,
                             @RequestParam String story,
                             @RequestParam("file") List<MultipartFile> file,
                             @RequestParam(value = "cf-turnstile-response", required = true) String turnstileKey,
                             @RequestParam(value = "field_token", required = true) String fieldToken,
                             @RequestParam(value = "submit_now", required = false) String fakeSubmit,
                             HttpSession session
                             ) throws ProtocolException {

        Long startTime = (Long) session.getAttribute("write_start_time");
        long currentTime = System.currentTimeMillis();

        // field_token 파싱 (형식: "실제필드명|허니팟필드명")
        String[] tokens = fieldToken.split("\\|");
        if (tokens.length != 2) {
            log.warn("Invalid field token format: {}, IPAddr: {}", fieldToken, request.getRemoteAddr());
            throw new AccessDeniedException("잘못된 요청입니다.");
        }

        String realNameField = tokens[0];
        String honeypotField = tokens[1];

        // 실제 name 값 가져오기
        String name = allParams.get(realNameField);
        String honeypotValue = allParams.get(honeypotField);

        // 1. 시간 검증 (5초 미만 컷)
        boolean isTooFast = (startTime == null || (currentTime - startTime) < 5500);

        // 2. 허니팟 검증 (값이 있으면 봇!)
        boolean isHoneypotFilled = (honeypotValue != null && !honeypotValue.isEmpty());

        // 3. 가짜 submit 버튼 클릭 검증 (submit_now 파라미터 존재하면 봇!)
        boolean isFakeSubmitClicked = (fakeSubmit != null);

        // 4. 턴스타일 검증
        boolean isTurnstileFailed = !turnstileService.getVerification(turnstileKey, request);

        // 5. 필드명 검증 (name으로 시작하는지 확인)
        boolean isInvalidFieldName = !realNameField.startsWith("name_") || !honeypotField.startsWith("name_");

        log.info("Debug - startTime: {}, currentTime: {}, diff: {}, honeypot: '{}', fakeSubmit: {}, realField: {}, honeypotField: {}, IPAddr: {}",
                startTime, currentTime, (startTime != null ? currentTime - startTime : "N/A"),
                honeypotValue, fakeSubmit, realNameField, honeypotField, request.getRemoteAddr());


        if (isTooFast || isHoneypotFilled || isFakeSubmitClicked || isTurnstileFailed || isInvalidFieldName) {
            log.warn("Bot detected - Fast: {}, Honeypot: {}, FakeSubmit: {}, Turnstile: {}, InvalidField: {}, IPAddr: {}",
                    isTooFast, isHoneypotFilled, isFakeSubmitClicked, isTurnstileFailed, isInvalidFieldName, request.getRemoteAddr());
            throw new AccessDeniedException("의심적인 활동입니다. 잠시 후 다시 시도해주세요.");
        }

        // name 필드 값이 없으면 오류
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("이름을 입력해주세요.");
        }

        // 성공 시 세션 비우기
        session.removeAttribute("write_start_time");

        // 파일이 없으면 비어있는 리스트 처리
        if(file == null || file.isEmpty()) {
            file = new ArrayList<>();
        }

        noteService.createNote(name, pw, title, story, file);
        return "redirect:/note";
    }

    /* 새 글 작성 */
    @GetMapping("/note/new")
    public String showNewNote(Model model, HttpSession session) {
        session.setAttribute("write_start_time", System.currentTimeMillis());
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);

        model.addAttribute("user", user);

        return "board/note/noteNew";
    }

    /* 글 세부 내용 조회 */
    @GetMapping("/note/{no}")
    public String showNoteDetail(@PathVariable("no") Long no, Model model,
                                 HttpSession httpSession) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        User user = userRepository.findByUsername(username);
        model.addAttribute("user", user);

        NoteDto note = noteService.getNoteByNo(no);
        if (note == null)  throw new IllegalArgumentException("해당 게시글을 찾을 수 없습니다.");

//        System.out.println(note.getNo());
        // 조회수 증가
        noteService.increaseHitCount(no, httpSession);

        model.addAttribute("bbsName", "note");
        model.addAttribute("bbsNo", no);
        model.addAttribute("note", note);

        return "board/note/noteDetail";
    }

    @PostMapping("/note/auth")
    public ResponseEntity<Resource> checkPassword(@RequestBody Map<String, String> payload,
                                                  HttpSession session) {

        Note note = noteRepository.findByNo(Long.valueOf(payload.get("no")));
        ResponseEntity<Resource> res = null;

        if (note == null ) res = ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        else if (note.getPw().equals(payload.get("password"))) {
            res =  ResponseEntity.status(HttpStatus.OK).body(null);

            session.setAttribute("notePassword", payload.get("password")); // 세션에 비밀번호 저장session
        }
        else {
            res = ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }

        return res;
    }

    /* 글 수정 */
    @GetMapping("/note/edit/{no}")
    public String showEditNoteForm(@PathVariable Long no, Model model,
                                   HttpSession session) {

        Note note = noteRepository.findByNo(no);
        if (!note.getPw().equals(session.getAttribute("notePassword"))) {
            model.addAttribute("errorCode", 401);
            model.addAttribute("errorMessage", "잘못된 접근입니다.");
            return "error/errorPage";
        }

        model.addAttribute("note", note);
        return "board/note/noteEdit";
    }

    @PostMapping("/note/edit")
    public String updateNote(@RequestParam Long no,
                             @RequestParam String title,
                             @RequestParam String name,
                             @RequestParam String pw,
                             @RequestParam String story,
                             @RequestParam("file") List<MultipartFile> file) {
        noteService.updateNote(no, title, name, pw, story, file);
        return "redirect:/note/" + no;
    }

    /* 글 삭제 */
    @PostMapping("/note/delete/{no}")
    public ResponseEntity<Resource> deleteNote(@PathVariable("no") Long no,
                                               @RequestBody Map<String, String> payload) {
        Note note = noteRepository.findByNo(no);

        ResponseEntity<Resource> res = null;

        if (note == null ) res = ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        //이것도 pw에 맞게 작성하면 삭제 가능
        if (note.getPw().equals(payload.get("password"))) {
            noteRepository.delete(note);
            res =  ResponseEntity.status(HttpStatus.OK).body(null);
        }
        else {
            res = ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }
            return res;
    }

    @GetMapping("/n/delete/{file}")
    public String deleteFile(@PathVariable String file, HttpServletRequest request){
        noteService.deleteFiles(file);
        String referer = request.getHeader("Referer");

        if (referer != null) return "redirect:" + referer;
        return "redirect:/exam";
    }

    private boolean isAuthorizedUser(String loggedInUsername) {
        // 관리자면 true
        return userService.isAdmin(loggedInUsername);
    }

}
