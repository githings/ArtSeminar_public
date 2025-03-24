package com.artineer.artineer_renewal.service;

import com.artineer.artineer_renewal.dto.UserDto;
import com.artineer.artineer_renewal.entity.User;
import com.artineer.artineer_renewal.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
@Component
public class UserService {
    private static final Logger log = LoggerFactory.getLogger(UserService.class);
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private HttpSession httpSession;

    public boolean isAdmin(String username) {
        if (username.equals("anonymousUser")) return false;
        User user = userRepository.findByUsername(username);
        return user.getRole().equals("ROLE_ADMIN");
    }


    public Page<User> paginationFindAllUsers(int pageNumber, int pageSize, Sort sort) {
        Pageable pageable = PageRequest.of(pageNumber - 1, pageSize, sort);
        return userRepository.findAll(pageable);
    }


    public void updatePasswordEncoder(User user, String newPassword) {
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    public ResponseEntity<String> checkSignUpValue(String valueName,
                                                   Map<String, String> payload) {

        User foundUser = switch (valueName) {
            case "username" -> userRepository.findByUsername(payload.get("value"));
            case "email" -> userRepository.findByEmail(payload.get("value"));
            case "tel" -> userRepository.findByTel(payload.get("value"));
            default -> null;
        };

        if (foundUser != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("invalid");
        }
        else {
            return ResponseEntity.status(HttpStatus.OK).body("valid");
        }
    }


// todo zip 코드는 카카오api에서 가져오는 건데 주소를 수정하지 않고 제출하면 zipcode 는 빈문자열이 저장될 수 있기에
//    이를 검사할 플래그 가 필요해 보임
    public boolean updateUser(String logInUsername, UserDto userDto, String clientIp) {

        if (!(
                logInUsername.equals( userDto.getUsername() )
                || isAdmin(logInUsername))
        ) return false;

        // 생년월일 포멧
        String formattedBirth = null;
        try {
            if (userDto.getBirth() != null && (!userDto.getBirth().isEmpty() || !isAdmin(logInUsername)) ) {
                DateTimeFormatter dbDtf = DateTimeFormatter.ofPattern("yyyy/MM/dd");
                formattedBirth = LocalDate.parse(userDto.getBirth(), dbDtf).format(dbDtf).toString();
            }
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("잘못된 날짜입니다.");
        }

        User oldUser = userRepository.findByUsername(userDto.getUsername());
        log.info("updating user by {}: {}", logInUsername, oldUser.toString());

        if (isAdmin(logInUsername)) {
            if (userDto.getPassword() !=null && !userDto.getPassword().isEmpty()) oldUser.setPassword( passwordEncoder.encode(userDto.getPassword()));
            if (userDto.getName() != null) oldUser.setName(userDto.getName());
            if (userDto.getSex() != null) oldUser.setSex(userDto.getSex());
            if (userDto.getBirth() != null)oldUser.setBirth(formattedBirth);
            if (userDto.getTel()!=null) oldUser.setTel(userDto.getTel());
            if (userDto.getEmail() != null)oldUser.setEmail(userDto.getEmail());
            if (userDto.getZipcode() != null && !userDto.getZipcode().isBlank())oldUser.setZipcode(userDto.getZipcode());
            if (userDto.getRoadAddress() != null) oldUser.setRoadAddress(userDto.getRoadAddress().isBlank() ? null : userDto.getRoadAddress());
            if (userDto.getDetailAddress() != null) oldUser.setDetailAddress(userDto.getDetailAddress().isBlank() ? null : userDto.getDetailAddress());
            if (userDto.getYear()!=null) oldUser.setYear(userDto.getYear());
            if (userDto.getRole() != null && !userDto.getRole().isBlank()) oldUser.setRole(userDto.getRole());
        } else {
            if (userDto.getPassword()!=null && !userDto.getPassword().isBlank()) oldUser.setPassword( passwordEncoder.encode(userDto.getPassword()));
            if (userDto.getName()!=null && !userDto.getName().isBlank()) oldUser.setName(userDto.getName());
            if (userDto.getSex()!=null && !userDto.getSex().isBlank()) oldUser.setSex(userDto.getSex());
            if (userDto.getBirth()!=null && !userDto.getBirth().isBlank()) oldUser.setBirth(formattedBirth);
            if (userDto.getTel()!=null && !userDto.getTel().isBlank()) oldUser.setTel(userDto.getTel());
            if (userDto.getEmail()!=null && !userDto.getEmail().isBlank()) oldUser.setEmail(userDto.getEmail());
            if (userDto.getZipcode()!=null && !userDto.getZipcode().isBlank()) oldUser.setZipcode(userDto.getZipcode());
            if (userDto.getRoadAddress()!=null && !userDto.getRoadAddress().isBlank()) oldUser.setRoadAddress(userDto.getRoadAddress());
            if (userDto.getDetailAddress()!=null && !userDto.getDetailAddress().isBlank()) oldUser.setDetailAddress(userDto.getDetailAddress());
            if (userDto.getYear()!=null) oldUser.setYear(userDto.getYear());
//            if (userDto.getRole()!=null && !userDto.getRole().isEmpty() && isAdmin(logInUsername)) oldUser.setRole(userDto.getRole());
        }


        userRepository.save(oldUser);

        return true;
    }

    public void changePassword(User user, String newPassword) {
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }



    public ResponseEntity<String> PostWithdrawal(Map<String, Object> payload,
                                                 String username) {

        User requestedUser = userRepository.findByUsername(username);
        User toDelete = userRepository.findByUsername((String) payload.get("username"));
        if (toDelete == null) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);

        String submitPassword = (String) (payload.get("password")!=null ? payload.get("password") : "");
        boolean isPwMatch = passwordEncoder.matches(submitPassword, toDelete.getPassword());

        if ( (!requestedUser.getUsername().equals( payload.get("username")) || !isPwMatch)  && !isAdmin(requestedUser.getUsername()) ) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
        }

//        해당 하드딜리트는 게시글 등 유저정보를 여전히 참조하야 하는 경우, 또, 동일 아이디 가입방지 등의 목적으로 소프트 방식으로 전환됨
//        서비스 약관에 따라, 민감한 정보는 스케쥴링 쿼리에 따라 제거되고, 필수정보만 남게 앞으로 구현해야 한다.
//        userRepository.deleteById(toDelete.getNo());
        toDelete.setDeletedAt(Timestamp.from(Instant.now()));
        userRepository.save(toDelete);
        log.info("deleted user: {}", toDelete.toString());
        if (!isAdmin(requestedUser.getUsername())) httpSession.invalidate();

        return ResponseEntity.status(HttpStatus.OK).body("success");
    }


}
