package com.artineer.artineer_renewal.service;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class FileService {
    @Value("${file.dir}")
    private String fileDir;

    // @Value는 인스턴스 생성 단계에서 주입되지 않음.
    @PostConstruct
    public void init() {
        File directory = new File(fileDir);
        if (!directory.exists()) {
            directory.mkdirs(); // 디렉토리 생성
        }
    }


    /**
     * 파일를 받아와 저장하는 메서드
     * 필수숙지! 경로가 포함되지 않는 오직 파일명과 그 확장자의 단일 문자열을 반환한다. 업로드가 실패하면 null 이 반환된다.
     * @param file 멀티파트파일만을 입력 받는다.
     * @return 확장자를 포함한 단일 파일명 문자열을 반환한다. 업로드가 실패하면 null 이 반환된다.
     */
    public String uploadMultipartFile(MultipartFile file) {
        if(file==null || file.isEmpty()) return null;

        String originalFilename = file.getOriginalFilename();
        String fileName = UUID.randomUUID().toString() + "_" + originalFilename;

        try {
            Path path = Paths.get(fileDir + fileName);
            System.out.println(path.toAbsolutePath());
            Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }


        return fileName;
    }


    // todo 게시글, 팝업 등 파일 업로드 기능이 구현된 곳에서 이 로직을 추가할 필요성
    /**
     * 파일 경로를 받아와 삭제하는 메서드,
     * 전역 프로퍼티의 경로가 기본 경로이다.
     * @param fileName 기본 설정 경로 하위에 있는 파일명
     *                 확장자까지 포함한다.
     * @return 삭제 성공 여부
     */
    public boolean deleteFile(String fileName) {
        boolean flag = false;

        try {
            Path path = Paths.get(fileDir + fileName);
            Files.delete(path);
            flag = true;
        } catch (Exception e) {
            e.printStackTrace();
            return flag;
        }

        return flag;
    }

    public boolean updateFilesByParsingHTML(String oldHTML, String newHTML) {
        Document oldDoc = Jsoup.parse(oldHTML);
        List<String> srcList = null;

        if (newHTML == null) {
            srcList = oldDoc.select("img")
                    .stream()
                    .map(img -> img.attr("src"))
                    .toList();
        }
        else {
            srcList = oldDoc.select("img")
                    .stream()
                    .filter(img -> !newHTML.contains(img.attr("src")))
                    .map(img -> img.attr("src"))
                    .toList();
        }


        try {
            for (String fileName : srcList) {
                fileName = fileName.split("/data/")[1];
                deleteFile(fileName);
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return false;
        }

        return true;
    }
}
