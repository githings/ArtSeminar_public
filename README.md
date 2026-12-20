> [!WARNING]
> **이 레포는 클론해 온 사본입니다.** 원본은 개발 레포 접근 권한이 필요하거나 실제 배포 중인 레포라서, 개인 레포로 복사해 왔습니다.
> 이에 따라 **PR·이슈 번호, 정적 파일, 문서 내 레퍼런스(링크·이슈/PR 참조 등)가 원본과 맞지 않을 수 있으니 유의해 주세요.**
> 
> 민감 정보가 담긴 설정 파일(`application*.properties`)은 보안을 위해 전체 커밋 히스토리에서 제외했습니다.

<div align="center">

<img src="docs/images/banner.png" alt="ARTINEER - 아티니어 Spring 사이트 개편" width="820">

# ARTINEER Renewal

**원광대학교 컴퓨터소프트웨어공학과 학술 동아리 아티니어(ARTINEER)의 홈페이지를<br>PHP에서 Spring 기반으로 새로 만든 2024 하반기 웹개발 세미나 프로젝트**

<br>

![Java](https://img.shields.io/badge/Java-007396?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring%20Security-6DB33F?style=flat-square&logo=springsecurity&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring%20Data%20JPA-6DB33F?style=flat-square&logo=spring&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-005F0F?style=flat-square&logo=thymeleaf&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=flat-square&logo=mysql&logoColor=white)
![Bootstrap](https://img.shields.io/badge/Bootstrap-7952B3?style=flat-square&logo=bootstrap&logoColor=white)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=flat-square&logo=javascript&logoColor=black)
![Cloudflare Turnstile](https://img.shields.io/badge/Cloudflare%20Turnstile-F38020?style=flat-square&logo=cloudflare&logoColor=white)

</div>

<br>

## 목차

1. [프로젝트 소개](#1-프로젝트-소개)
2. [왜 만들게 되었나](#2-왜-만들게-되었나)
3. [어떻게 시작했나](#3-어떻게-시작했나)
4. [회의와 논의 과정](#4-회의와-논의-과정)
5. [스프링 학습 과정](#5-스프링-학습-과정)
6. [프로젝트 착수](#6-프로젝트-착수)
7. [구현 사항](#7-구현-사항)
8. [어려움과 시행착오](#8-어려움과-시행착오)
9. [결과](#9-결과)
10. [감사의 말](#10-감사의-말)

<br>

## 1. 프로젝트 소개

> **ARTINEER**는 *Artist + Engineer*의 합성어로, 2017년부터 활동해 온 원광대학교 컴퓨터소프트웨어공학과의 학술 동아리입니다.

이 저장소는 동아리의 기존 PHP 홈페이지를 **Spring Boot · Spring Security · Spring Data JPA · Thymeleaf · MySQL** 스택으로 옮긴 결과물입니다.
여름방학에 자바 기초부터 스프링을 배우기 시작한 4명의 팀원이 가을 학기 동안 페이지를 나눠 개발했고, 2024년 12월 최종 발표까지 진행했습니다.

| 항목 | 내용 |
| :-- | :-- |
| 기간 | 2024.07 ~ 2024.12 (학습 7 ~ 8월 · 개발 9 ~ 12월) |
| 형태 | 아티니어 2024 하반기 웹개발 세미나 — 웹사이트 개편 |
| 팀원 | [@githings](https://github.com/githings) · [@yeon0322](https://github.com/yeon0322) · [@chacha022](https://github.com/chacha022) · [@dhoyaj](https://github.com/dhoyaj) (4명) |
| 멘토 | [@hyeonji0409](https://github.com/hyeonji0409) 님 (아티니어 졸업생) · [@toranzam](https://github.com/toranzam) (스터디) |

### 기술 스택

<p align="center"><img src="docs/images/tech-stack.png" alt="기술 스택 - Spring, Spring Boot, Spring Data JPA, Spring Security, MySQL, Thymeleaf, GitHub, IntelliJ" width="720"></p>

| 구분 | 기술 |
| :-- | :-- |
| Backend | Java, Spring Boot, Spring Security, Spring Data JPA |
| Frontend | Thymeleaf, HTML / CSS, JavaScript, Bootstrap (Arsha 템플릿) |
| Database | MySQL |
| 외부 연동 | Cloudflare Turnstile (봇 차단), 도로명주소 API (주소 검색), 이메일 인증 |
| 협업 · 도구 | Git / GitHub, IntelliJ IDEA, Notion (일정표 · 학습 노트), Discord |

<br>

## 2. 왜 만들게 되었나

<p align="center"><img src="docs/images/why-renewal.png" alt="아티니어 사이트 개선 - 기존의 PHP 구조를 스프링 스택으로 전환, 페이지별 기능 유지와 새로운 기능 추가" width="760"></p>

아티니어 홈페이지는 공지사항, 시험 족보, 갤러리, 방명록처럼 동아리의 활동 기록이 쌓여 있는 공간이지만, 오래된 PHP 사이트라 여러 한계가 있었습니다.

> 개편 전 원본 PHP 사이트의 코드는 [seongjunkim/Artineer](https://github.com/seongjunkim/Artineer) 저장소에 있습니다.

- **PHP 기반의 오래된 구조** — 오래전에 만들어진 PHP 사이트를 동아리원들이 배우고 있는 Java · Spring 스택으로 옮겨, 앞으로도 직접 관리하고 발전시킬 수 있게 하고 싶었습니다.
- **부족한 회원 기능** — 사이트 안에서 회원 탈퇴를 할 수 없었고, 아이디 · 비밀번호 찾기 기능도 없었습니다.
- **악성 봇 유입** — 사이트에 악성 봇이 유입된다는 의견이 있었습니다.
- **동아리 소개 부재** — 처음 방문한 사람에게 동아리를 소개하는 ABOUT 페이지가 없었습니다.

그래서 이번 세미나의 목표를 두 가지로 정했습니다.

1. **기존 PHP 구조 → 스프링 스택으로 전환**
2. **페이지별 기능은 그대로 유지하면서, 필요한 기능은 새로 추가**

그리고 이 개편 작업이 스프링을 처음 배우는 팀원들에게 실제로 쓰일 서비스를 만들어 보며 성장하는 **실전형 세미나**가 되도록 했습니다.

<br>

## 3. 어떻게 시작했나

2024년 여름방학, 하반기 세미나 주제를 **"아티니어 웹사이트 개편"** 으로 정하고 학습부터 시작했습니다.

| 시작 | 활동 | 자료 |
| :-- | :-- | :-- |
| 2024.07.02 ~ | 매주 화요일 21시, **React 강의** | Notion (비공개) |
| 2024.07.08 ~ | **스프링 학습 시작** — 월 · 수 · 금 학습 노트 작성 | [팀원별 학습 노트](#5-5-팀원별-학습-노트) |
| 2024.07.20 ~ | 매주 토 · 일 13:00 ~ 16:00, **스프링 실습 실시간 강의** | [Artineer-Study](https://www.notion.so/Artineer-Study-06fe665f3fe04a09a2233b45bd29cf77) |

세미나를 진행하던 중 **"계획성이 부족하다"** 는 피드백을 받았고, 이를 계기로 **[@hyeonji0409](https://github.com/hyeonji0409) 강사님**의 도움을 받아 주차별 목표와 진행 상태를 한눈에 볼 수 있는 **17주 일정표**를 만들었습니다.
이후 주차별 진행 상황을 이 일정표로 팀 내에 공유하기로 했습니다.

<p align="center"><img src="docs/images/plan-17weeks.jpg" alt="Notion으로 관리한 17주 세미나 일정표" width="760"><br><sub>Notion으로 관리한 주차별 일정표 (8월 말 기준)</sub></p>

<details>
<summary><b>17주 일정표 펼쳐 보기</b></summary>

| 주차 | 날짜 | 주제 |
| :-: | :-- | :-- |
| 1 | 7/8 ~ 7/12 | IntelliJ 개발 환경 설정 및 인프런 강의 ~ 반복문 |
| 2 | 7/15 ~ 7/19 | 인프런 강의 섹션 6 ~ 마지막까지 |
| 3 | 7/20 ~ 7/21 | 스프링의 개념 및 CRUD 실습 |
| 4 | 7/27 ~ 7/28 | 스프링의 개념 및 CRUD 실습 |
| 5 | 8/3 ~ 8/4 | 스프링 Security, DB 설계 과제 확인 |
| 6 | 8/10 ~ 8/11 | 스프링 Security 및 CRUD 실습 과제 (Gallery 만들기) |
| 7 | 8/17 ~ 8/18 | 마인드맵, DB 설계, CRUD 실습 과제 (Gallery 만들기) |
| 8 | 8/24 ~ 8/25 | Spring Security 개념 설명 및 스프링 실행 구조 정리, 프론트엔드 프로토타입 설계, JavaScript · CSS 적용 방법 설명 |
| 9 | 8/31 ~ 9/1 | 프로젝트 역할 나누기 및 프론트엔드 작업 시작, Git 협업 |
| 10 | 9/5 ~ 9/6 | FrontEnd 개발 |
| 11 | 9/14 ~ 9/15 | FrontEnd 작업 (추석 연휴로 세미나는 쉬어 감) |
| 12 | 9/21 ~ 9/22 | BackEnd 개발 시작 — 작성된 부분에 DB 연결 |
| 13 ~ 15 | 9/28 ~ 10/13 | BackEnd 개발 |
| 16 | 10/19 ~ 10/20 | 오류 점검 |
| 17 | 10/26 ~ 10/27 | 오류 점검 및 최종 마무리 |

</details>

<br>

## 4. 회의와 논의 과정

### 4-1. 마인드맵으로 기능 브레인스토밍

"어떤 사이트를 만들 것인가"부터 함께 정했습니다. 팀원 각자 필요하다고 생각하는 기능을 마인드맵에 모두 꺼내 놓고, 이를 바탕으로 페이지별 인터페이스를 설계했습니다.

<p align="center"><img src="docs/images/mindmap-and-wireframes.png" alt="마인드맵 설계와 인터페이스 디자인 설계" width="760"></p>

| 분류 | 논의한 기능 |
| :-- | :-- |
| 회원가입 · 로그인 | 이메일 인증, 입력값 검증(validation), 비밀번호 암호화(SHA), 아이디 · 비밀번호 찾기, 중복 체크 |
| 회원 | 내가 쓴 글 · 댓글 확인, 회원 탈퇴, 비밀번호 변경, 회원정보 수정, 스크랩한 글 확인, 최근 로그인 기록 |
| 관리자 | 회원 관리(등급 조정), 권한 승인, 공지 띄우기, 게시글 삭제 |
| 게시판 | 공지사항, about, 가입인사, 방명록, 족보 게시판, 갤러리, 스터디, 자유 · 건의 게시판, 검색, 페이지네이션 |
| 기타 | 캘린더(동아리 회의 · 스터디 일정), 댓글 알림, 스크랩, 게시글 · 댓글 필터링, 다른 카페 연결 |

댓글을 부모 / 자식의 계층형으로 저장하자는 의견처럼, 게시판 · 회원 · 관리자 테이블에 들어갈 필드까지 이 단계에서 함께 정리했습니다.

<details>
<summary><b>마인드맵 원본 보기</b></summary>
<br>
<p align="center"><img src="docs/images/mindmap-full.png" alt="Artineer 홈페이지 마인드맵 원본" width="640"></p>
</details>

### 4-2. 와이어프레임과 DB 초안

팀원마다 메인 · 게시판 · 마이페이지 · 회원가입 / 로그인 화면을 나눠 맡아 와이어프레임을 그렸고, DB 설계 과제로 ERD 초안도 직접 작성했습니다.

<table>
  <tr>
    <td align="center"><img src="docs/images/wireframe-board-list.png" alt="가입인사 게시판 와이어프레임" width="400"><br><sub>가입인사 게시판 — 페이지당 8 ~ 10개 게시글 미리 보기</sub></td>
    <td align="center"><img src="docs/images/wireframe-board-write.png" alt="게시글 작성 와이어프레임" width="400"><br><sub>글 작성 — select로 글을 올릴 게시판 선택</sub></td>
  </tr>
</table>

<p align="center"><img src="docs/images/erd-draft.png" alt="DB 설계 과제로 작성한 ERD 초안" width="520"><br><sub>DB 설계 과제로 작성한 ERD 초안 (회원 · 관리자 · 게시판)</sub></p>

### 4-3. 페이지 분담과 상호 피드백

디자인 단계에서는 다음 원칙을 정하고 회의를 진행했습니다.

- **개선 원칙** — 기존 아티니어 사이트의 구조와 기능은 크게 바꾸지 않는 범위에서 개선점을 찾는다.
- **디자인 분담** — 팀원별로 페이지 디자인을 나눠 맡고, 다른 사이트들의 페이지를 참고해 시안을 만든다.
- **상호 피드백** — 팀 회의에서 서로의 시안에 피드백을 주고받고, 이를 반영해 프론트엔드 프로토타입을 확정한다.
- **공유 방식** — 개발하면서 알게 된 핵심 로직과 학습 내용은 블로그나 실시간 메신저로 팀에 공유한다.

### 4-4. 11월 중간 보고 — 운영진 피드백과 우선순위

11월 초 중간 보고에서 동아리 운영진(부장 · 학술과장 등)에게 받은 피드백을 정리해, 남은 기간의 우선순위를 다시 세웠습니다.

| 피드백 | 논의 내용 | 결과 |
| :-- | :-- | :-- |
| 기존 사이트는 사이트 안에서 회원 탈퇴가 불가능한데, 해결했나? | 마이페이지 담당에게 탈퇴 기능 인수인계 | ✅ 마이페이지에 **회원 탈퇴** 추가 |
| 아이디 찾기 · 비밀번호 찾기 / 변경은 구현되어 있나? | 프론트는 완성, 백엔드 처리와 이메일 서버 설정이 과제 | ✅ **이메일 인증번호 기반 계정 찾기** 구현 |
| SNS 계정으로도 가입할 수 있으면 좋겠다 | 구글 · 네이버 · 카카오 OAuth 적용 검토 | 🔜 추후 과제 |
| 기존의 '노트' 페이지는 어떻게 되나? | 기존 페이지의 용도부터 파악하기로 함 | ✅ **방명록(Note)** 게시판으로 재구성 |
| 동아리 로고가 오래되어 새 사이트와 맞지 않을 수 있다 | 세미나 팀과 협의 | ✅ 헤더에 새 로고 적용 |

> **우선순위** &nbsp; 회원 탈퇴 → 회원 찾기 → SNS 로그인 → 로고 · 노트 페이지

이 밖에도 회원가입 시 눈 아이콘으로 비밀번호 보기(✅ 반영), 개발 막바지의 통합 테스트, 브라우저 로컬 시간과 서버 UTC 시간의 차이, 권한 없는 사용자가 회원 삭제나 DB 조회 · 수정을 할 수 있는지에 대한 점검, 실제 배포 방식(호스팅 서버 vs 자체 서버) 등이 함께 논의되었습니다.

<br>

## 5. 스프링 학습 과정

자바 기초 → 스프링 CRUD → Spring Security → 실습 과제 순서로 단계를 밟았습니다. 주말에는 실시간 강의로 함께 실습하고, 평일에는 각자 학습 노트를 정리했습니다.

| 기간 | 학습 내용 | 실습 결과물 |
| :-- | :-- | :-- |
| 7/8 ~ 7/19 | 자바 기초 — 인프런 「김영한의 자바 입문 - 코드로 시작하는 자바 첫걸음」, IntelliJ 환경 설정 | 노션 학습 노트 |
| 7/20 ~ 7/21 | 스프링 부트의 개념과 구조, 템플릿 엔진의 동작 원리와 문법, MVC 패턴 | 학점 등록 페이지 (Create) |
| 7/27 ~ 7/28 | CRUD 실습 — 상세 페이지 조회 · 수정 · 삭제 | 학점 기록표 CRUD |
| 8/3 ~ 8/4 | Spring Security — 인증과 인가, 회원가입 · 로그인 | 로그인 연동 학점 기록표 |
| 8/10 ~ 8/18 | 실습 과제 — 배운 내용으로 Gallery 사이트 직접 만들기 | 팀원별 Gallery 사이트 |
| 8/24 ~ 8/25 | Spring Security 원리, 스프링 실행 구조 정리 | 프론트엔드 프로토타입 |

### 5-1. 자바 기초와 개발 환경

첫 2주는 인프런 「김영한의 자바 입문」 강의로 변수, 연산자, 조건문, 반복문, 스코프와 형변환 같은 자바 기초를 다지고 IntelliJ로 개발 환경을 세팅했습니다. 배운 내용은 각자 노션에 정리했습니다.

<p align="center"><img src="docs/images/study-java-notes.png" alt="자바 입문 학습 노트 목차" width="220"><br><sub>노션에 정리한 자바 입문 학습 노트</sub></p>

### 5-2. 스프링 CRUD — 학점 기록표 만들기

스프링 부트의 동작 구조와 템플릿 엔진 문법을 배운 뒤, 학점을 등록 · 조회 · 수정 · 삭제하는 **학점 기록표**로 CRUD를 연습했습니다. 부트스트랩 Form으로 화면을 만들고, 페이지 경로를 설정하고, 입력한 값이 DB에 저장되는 흐름까지 확인했습니다.

- **MVC 패턴** — Model · View · Controller로 역할을 나눠 요청을 처리하는 디자인 패턴
- **어노테이션** — `@GetMapping`, `@PostMapping` 등으로 요청 URL과 컨트롤러 메서드를 연결

<p align="center"><img src="docs/images/study-controller.png" alt="학점 기록표 컨트롤러 코드" width="760"><br><sub>학점 기록표의 컨트롤러 코드</sub></p>

<table>
  <tr>
    <td align="center"><img src="docs/images/study-grades-create.png" alt="학점 등록 화면" width="300"><br><sub>Create — 학점 등록</sub></td>
    <td align="center"><img src="docs/images/study-grades-read.png" alt="학점 상세 화면" width="150"><br><sub>Read — 학생 이름 링크로 이동한 상세 페이지</sub></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/images/study-grades-update.png" alt="학점 수정 화면" width="400"><br><sub>Update — 작성한 학점 수정</sub></td>
    <td align="center"><img src="docs/images/study-grades-delete.png" alt="학점 삭제 화면" width="400"><br><sub>Delete — 새 학점 등록 및 이전 학점 삭제</sub></td>
  </tr>
</table>

### 5-3. Spring Security — 인증과 인가

CRUD 게시판에 로그인을 붙이기 위해 Spring Security를 배웠습니다. 인증 · 인가 같은 보안 기능은 직접 만들면 많은 자원이 드는 영역이라, 검증된 프레임워크에 맡기고 애플리케이션 개발에 집중하는 방법을 익혔습니다.

```java
@EnableWebSecurity
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth
                        .requestMatchers("/grades", "/signUp", "/login").permitAll() // 로그인 없이 접근 가능
                        .anyRequest().authenticated())                               // 나머지는 인증 필요
                .formLogin(form -> form
                        .loginPage("/login").permitAll()
                        .defaultSuccessUrl("/grades"))
                .cors(AbstractHttpConfigurer::disable)
                .csrf(AbstractHttpConfigurer::disable)
                .headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::disable));
        return http.build();
    }
}
```

<sub>※ 세미나 실습에서 작성한 학습용 코드입니다.</sub>

<table>
  <tr>
    <td align="center"><img src="docs/images/study-signup.png" alt="실습 회원가입 화면" width="400"><br><sub>회원가입</sub></td>
    <td align="center"><img src="docs/images/study-login.png" alt="실습 로그인 화면" width="400"><br><sub>가입한 정보로 로그인</sub></td>
  </tr>
</table>

> 내용도 많고 복잡해서 추가 학습이 필요해 보인다. 다만 잘 만들어진 프레임워크라서, 기본적인 사용법만 익혀도 기본적인 적용에는 무리가 없을 것이다.
> — **[@githings](https://github.com/githings)**, 3차 중간보고서 중

### 5-4. 실습 과제 — 각자 만든 Gallery 사이트

8월 10일부터 2주 동안, 배운 내용을 모두 합쳐 **Gallery 사이트를 각자 처음부터** 만들었습니다. HTML로 홈 · 글쓰기 · 상세 · 수정 페이지를 디자인하고, 스프링으로 기능을 연결한 뒤, Spring Security로 회원가입과 로그인까지 붙였습니다.

<table>
  <tr>
    <td align="center"><img src="docs/images/study-gallery-githings.jpg" alt="githings의 Gallery 사이트" width="400"><br><sub><b><a href="https://github.com/githings">@githings</a></b> — 작성자 이름 비교로 게시글 권한 판단, JPG 업로드 후 서버에서 이미지를 직렬화해 전송</sub></td>
    <td align="center"><img src="docs/images/study-gallery-dhoyaj.jpg" alt="dhoyaj의 Gallery 사이트" width="400"><br><sub><b><a href="https://github.com/dhoyaj">@dhoyaj</a></b> — Thymeleaf로 홈 · 글쓰기 · 상세 · 수정 페이지 구성</sub></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/images/study-gallery-yeon0322.png" alt="yeon0322의 Gallery 사이트" width="400"><br><sub><b><a href="https://github.com/yeon0322">@yeon0322</a></b> — 회원가입 · 로그인, 게시글 등록 · 상세 · 수정 · 삭제</sub></td>
    <td align="center"><img src="docs/images/study-gallery-chacha022.png" alt="chacha022의 Gallery 사이트" width="400"><br><sub><b><a href="https://github.com/chacha022">@chacha022</a></b> — 로그인한 사용자만 작성 가능, 첨부 이미지 업로드</sub></td>
  </tr>
</table>

### 5-5. 팀원별 학습 노트

| 팀원 | 스프링 프레임워크 학습 노트 |
| :-: | :-- |
| [@githings](https://github.com/githings) | [Notion 바로가기](https://absorbing-pajama-ecd.notion.site/JAVA-2c588cc0b6e348319ccf04b713fa2795) |
| [@yeon0322](https://github.com/yeon0322) | [Notion 바로가기](https://ninth-agenda-b23.notion.site/f06ad050f91742f18e2153b36971910d?pvs=4) |
| [@dhoyaj](https://github.com/dhoyaj) | [Notion 바로가기](https://harmless-mantis-2e3.notion.site/a3b9ccf9a252477ab6ce91bce9def73f?pvs=4) |
| [@chacha022](https://github.com/chacha022) | [Notion 바로가기](https://auspicious-veil-195.notion.site/66a600673bb3474c98aa64495284da35?pvs=4) |

### 5-6. 학습하며 느낀 점

> 세미나를 통해 단기간에 많은 내용을 공부하다 보니 기초적인 부분에서 부족함을 느꼈다. 특히 HTML, CSS, JS에 대한 추가 학습이 필요하다는 것을 깨달았다. 세미나에서 스프링을 배우고, 스터디로 React를 공부하면서 웹 개발에 대한 흥미가 더욱 커졌다.
> — **[@dhoyaj](https://github.com/dhoyaj)**

> 아직 배울 부분이 많지만 여름방학 동안 재미있게 배웠다. 연습용 사이트를 만들어 보면서 따로 구현하고 싶은 기능이 생겨 스스로 공부해 보게 되었다.
> — **[@yeon0322](https://github.com/yeon0322)**

<br>

## 6. 프로젝트 착수

8월 말, 학습을 마무리하고 본격적으로 개편 작업에 들어갔습니다.

### 6-1. 역할 분담

8월 24 ~ 25일 세미나에서 페이지별 담당과 디자인 구성을 나눴고, 8월 31일 ~ 9월 1일에 역할을 확정하며 프론트엔드 작업과 Git 협업을 시작했습니다.

| 이름 | 담당 |
| :-: | :-- |
| **[@githings](https://github.com/githings)** | 회원가입 · 계정 찾기, 관리자 페이지(회원 · 일정 · 배너 관리), 캘린더 기능 |
| **[@yeon0322](https://github.com/yeon0322)** | 메인 페이지, ABOUT 페이지 |
| **[@chacha022](https://github.com/chacha022)** | 게시판(공지사항 · 족보 · 프로젝트 등), 갤러리, 방명록 및 기타 페이지 |
| **[@dhoyaj](https://github.com/dhoyaj)** | 마이페이지, 작성한 글 · 댓글 관리 |

### 6-2. 협업 환경 구성

<p align="center"><img src="docs/images/github-repo.png" alt="팀 협업을 위해 만든 GitHub 저장소" width="760"><br><sub>팀 협업을 위해 만든 GitHub 저장소 — "아티니어 동아리의 기존 PHP 사이트를 스프링으로 전환하는 프로젝트"</sub></p>

- **GitHub** — 저장소를 만들어 팀 협업 환경을 구성하고, 각자 작업한 코드를 합쳐 나갔습니다. Git 사용법은 개별 학습과 동아리 강의, 정규 수업에서 익혀 나가기로 했습니다.
- **Notion** — 주차별 일정표와 개인 학습 노트를 관리했습니다.
- **Discord** — `.gitignore` 같은 설정 파일과 코드를 실시간으로 공유했습니다.

### 6-3. 디자인 방향과 프론트엔드 프로토타입

모든 화면을 처음부터 새로 만들기보다는, **기존 사이트의 테마와 레이아웃을 유지하면서 UI를 간결하게 개선**하기로 했습니다. 이를 위해 무료 부트스트랩 템플릿인 [Arsha (BootstrapMade)](https://bootstrapmade.com/arsha-free-bootstrap-html-template-corporate/)를 바탕으로 삼았습니다.

첫 프로토타입으로 로그인 · 회원가입 · 계정 찾기 화면을 만들었습니다.

<table>
  <tr>
    <td align="center"><img src="docs/images/proto-login.png" alt="로그인 프로토타입" width="300"><br><sub>로그인 — 헤더 드롭다운에서 바로 로그인하던 방식을 별도 페이지로 분리</sub></td>
    <td align="center"><img src="docs/images/proto-signup.png" alt="회원가입 프로토타입" width="300"><br><sub>회원가입 — 입력 검증 설계 (아래 설명)</sub></td>
    <td align="center"><img src="docs/images/proto-find-account.png" alt="계정 찾기 프로토타입" width="190"><br><sub>계정 찾기 — 기존에 없던 기능</sub></td>
  </tr>
</table>

회원가입 프로토타입에서 정한 입력 방식은 최종 구현까지 이어졌습니다.

- **(가)** placeholder가 입력창 위쪽 라벨로 올라가는 애니메이션
- **(나)** 정규식 패턴 검사로 올바른 형식의 값만 입력
- **(다)** 아이디처럼 유일해야 하는 값은 입력 이벤트마다 `fetch`로 즉시 중복 검사
- **(라)** 주소는 사람마다 쓰는 방식이 제각각이라(예: 익산 원광대 / 익산시 원광대학교 / 전북 익산) **도로명주소 API**로 정규화된 값을 받음

### 6-4. 전체 일정

<p align="center"><img src="docs/images/timeline.png" alt="프로젝트 계획 - 7/8~7/19 환경 설정 및 인프런 강의 복습, 7/20~7/28 스프링 개념 및 CRUD 실습, 8/17~8/25 스프링 Security와 CRUD 실습 과제, 8/31~9/1 역할 분배와 FE 작업 시작, 9/1~11/2 Git 협업 및 FE/BE 작업, 11/4~12/2 수정 작업 및 마무리" width="760"></p>

<br>

## 7. 구현 사항

기존 사이트의 메뉴 구성(**ABOUT · NOTICE · ACTIVITY · DATA**)은 그대로 유지하면서, 페이지마다 기능을 보강했습니다.

### 7-1. 메인 페이지 · @yeon0322

<p align="center"><img src="docs/images/main-page.png" alt="메인 페이지" width="760"></p>

- 동아리 활동 사진 슬라이드, 주요 활동(MAJOR ACTIVITY), 아티니어 캘린더, 오시는 길(지도)로 메인 화면을 구성했습니다.
- **텍스트 애니메이션** — "We are ARTINEER!" 아래의 Website · Security · Game … 키워드가 타이핑되듯 바뀝니다.
- **반응형 헤더** — 화면이 좁아지면 햄버거 메뉴로 전환되고, 하위 메뉴를 펼쳐 볼 수 있습니다.

<table>
  <tr>
    <td align="center"><img src="docs/images/main-text-animation.png" alt="텍스트 애니메이션" width="400"><br><sub>텍스트 애니메이션</sub></td>
    <td align="center"><img src="docs/images/main-responsive-header.png" alt="반응형 헤더 전환" width="400"><br><sub>반응형 헤더 전환</sub></td>
  </tr>
</table>

### 7-2. ABOUT 페이지 · @yeon0322

<p align="center"><img src="docs/images/about-page.png" alt="ABOUT 페이지" width="760"></p>

- 기존 사이트에 없던 **동아리 소개 페이지**를 새로 만들었습니다.
- **인사말** 탭에는 동아리 소개와 사진을, **학습 / 행사** 탭에는 분야별 스터디 · 세미나 / 프로젝트 · 자체 강의 소개를 담았습니다.

### 7-3. 회원가입 · @githings

<p align="center"><img src="docs/images/signup.png" alt="회원가입 화면" width="760"></p>

- 여러 input 타입 대신 **텍스트 타입으로 값을 받고**, 입력과 동시에 **중복 검사 · 형식 검사**가 자동으로 이루어집니다.
- **도로명주소 API**로 주소를 검색해 입력하고, 상세 주소는 따로 받습니다.
- 눈 아이콘으로 입력한 비밀번호를 확인할 수 있습니다.
- 악성 봇이 유입된다는 의견에 따라 CAPTCHA의 일종인 **Cloudflare Turnstile**을 적용해 봇 유입을 막았습니다.

### 7-4. 계정 찾기 · @githings

<p align="center"><img src="docs/images/find-account.png" alt="계정 찾기 화면" width="760"></p>

- 기존 사이트에 없던 **아이디 찾기 · 비밀번호 찾기**를 추가했습니다.
- 가입할 때 등록한 이메일로 인증번호를 보내고, 인증번호가 확인되면 계정을 찾을 수 있습니다.

### 7-5. 관리자 페이지 · @githings

<p align="center"><img src="docs/images/admin-page.png" alt="관리자 페이지 - 회원 관리와 회원 정보 수정" width="760"><br><sub>※ 테스트 계정의 연락처 · 주소 정보는 흐림 처리했습니다.</sub></p>

- **회원 관리** — 검색 항목, 성별 · 권한 필터, 정렬 기준과 순서를 조합해 회원을 조회하고 페이지네이션으로 나눠 봅니다.
- **회원 정보 수정** — 모달에서 회원 정보와 권한(가입 대기, `ROLE_GUEST` 등)을 수정하거나 회원을 제거할 수 있습니다.
- **일정 · 배너 관리** — 캘린더 일정과 배너(팝업) 관리 페이지도 필드만 다를 뿐 같은 구조로 만들었습니다.

### 7-6. 데이터베이스

<p align="center"><img src="docs/images/db-schema-change.png" alt="기존 개념 스키마와 변경된 개념 스키마" width="760"></p>

- 기존 PHP 사이트의 DB 스키마를 ERD로 정리한 뒤 전체 구조는 그대로 이어받았습니다.
- 크게 바꾸지 않고 `zipcode` · `road_address` · `detail_address` · `deleted_at` 등 **회원(member) 필드를 보강**하고, **일정(`calendar_event`) · 배너(`popup`) 테이블**을 추가했습니다.

### 7-7. 마이페이지 · @dhoyaj

<p align="center"><img src="docs/images/mypage-design.png" alt="마이페이지 디자인 시안" width="760"><br><sub>마이페이지 디자인 시안 — 회원 정보 / 작성한 글 · 댓글</sub></p>

- 시안을 바탕으로 **왼쪽 사이드바**(계정: 회원정보 · 회원탈퇴 / 활동: 작성한 글 · 작성한 댓글 / 로그아웃)와 **메인 헤더**를 넣어 구현했습니다.
- **회원 정보 조회 · 수정**과, 11월 피드백을 반영한 **회원 탈퇴**를 지원합니다.
- 내가 **작성한 글**(번호 · 제목 · 댓글 수 · 날짜 · 조회수)과 **작성한 댓글**을 모아 볼 수 있습니다.

<table>
  <tr>
    <td align="center" colspan="2"><img src="docs/images/mypage-profile.png" alt="마이페이지 회원 정보" width="640"><br><sub>회원 정보 · 정보 수정</sub></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/images/mypage-posts.png" alt="작성한 글 목록" width="400"><br><sub>작성한 글 목록</sub></td>
    <td align="center"><img src="docs/images/mypage-comments.png" alt="작성한 댓글 목록" width="400"><br><sub>작성한 댓글 목록</sub></td>
  </tr>
</table>

### 7-8. 게시판 · @chacha022

<table>
  <tr>
    <td align="center"><img src="docs/images/notice-search.png" alt="공지사항 검색 기능" width="400"><br><sub>게시판 검색 기능 추가</sub></td>
    <td align="center"><img src="docs/images/gallery-layout.png" alt="프로젝트 게시판 카드 배치" width="400"><br><sub>카드형 배치 — 한 줄에 2개씩, 총 6개</sub></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/images/post-detail.png" alt="세부 글 화면" width="400"><br><sub>세부 글 — 파일 다운로드 · 댓글 UI 개선</sub></td>
    <td align="center"><img src="docs/images/post-edit.png" alt="글 수정 화면" width="400"><br><sub>수정 — 에디터 이미지 삽입 · 첨부 파일 모달</sub></td>
  </tr>
</table>

- **검색** — 공지사항 · 시험 족보 등 게시판에서 검색 조건(제목 등)으로 게시글을 찾을 수 있습니다.
- **카드형 게시판** — 프로젝트 게시판은 한 줄에 2개씩, 한 페이지에 6개의 카드로 배치하고, 이미지가 없는 글에는 기본 썸네일을 보여 줍니다.
- **세부 글** — 첨부 파일을 드롭다운으로 내려받을 수 있고, 댓글 영역의 CSS를 다듬었습니다.
- **글 수정** — 에디터로 본문 중간에 사진을 넣을 수 있고, 등록된 첨부 파일은 모달로 확인하고 삭제할 수 있습니다.

### 7-9. 방명록 · @chacha022

<table>
  <tr>
    <td align="center"><img src="docs/images/guestbook.png" alt="방명록 목록과 글쓰기" width="400"><br><sub>이름 · 비밀번호로 글 작성</sub></td>
    <td align="center"><img src="docs/images/guestbook-auth.png" alt="방명록 비밀번호 확인과 댓글" width="400"><br><sub>비밀번호 확인 후 수정 · 삭제, 회원 전용 댓글</sub></td>
  </tr>
</table>

- 기존 사이트의 '노트' 페이지를 **방명록(Note)** 으로 새로 구성했습니다.
- 로그인하지 않아도 **이름과 비밀번호만으로 글을 작성**할 수 있습니다.
- 수정 · 삭제는 **작성할 때 입력한 비밀번호가 맞아야만** 가능하고, 댓글은 회원만 작성할 수 있습니다.

<br>

## 8. 어려움과 시행착오

### 8-1. 공통 — 작업물을 합칠 때 생긴 오류

<p align="center"><img src="docs/images/git-merge-issue.png" alt="작업물을 합칠 때 발생한 오류와 .gitignore 공유" width="640"></p>

각자 만든 코드를 하나로 합치는 과정에서 오류가 발생했습니다. [gitignore.io](https://www.toptal.com/developers/gitignore)로 `java, intellij, windows, macos, gradle` 템플릿을 만들어 팀 전체의 `.gitignore`를 통일하고, `application.properties`를 추가 제외 대상으로 지정해 문제를 정리했습니다.

### 8-2. 파트별 시행착오

| 파트 | 어려웠던 점 |
| :-- | :-- |
| **메인 · ABOUT**<br>([@yeon0322](https://github.com/yeon0322)) | 템플릿과 기존 코드의 구조를 이해하는 데 시간이 걸림 · 페이지 디자인 자체의 어려움 · 기존에 없던 ABOUT 페이지의 소개 문구를 새로 정리해야 했음 |
| **회원가입 · 관리자**<br>([@githings](https://github.com/githings)) | 메서드 이름 쿼리의 논리 연산 우선순위 · ORM으로 복잡한 쿼리를 작성하는 방법 · 검색 데이터를 페이지 이동 간에 어떻게 유지할지 · 화면 크기별 CSS 처리와 중복 코드 |
| **마이페이지**<br>([@dhoyaj](https://github.com/dhoyaj)) | 기존 사이트를 하나하나 분석하는 데 많은 시간과 노력이 듦 · 헤더를 삽입하는 과정에서 CSS가 충돌해 전체 CSS를 수정 · CSS 관련 오류가 가장 해결하기 어려웠음 |
| **게시판 · 갤러리**<br>([@chacha022](https://github.com/chacha022)) | 코드 간의 연결 관계를 정확히 이해해야 했음 · 관련 지식을 배우면서 동시에 만들다 보니 오류가 많았고 제작에 오랜 시간이 걸림 |

#### 🔍 메서드 이름 쿼리의 AND / OR 우선순위

관리자 페이지의 회원 검색은 검색 항목, 성별, 권한 등 여러 조건을 조합해야 했습니다. 그런데 Spring Data JPA의 메서드 이름 쿼리는 괄호를 쓸 수 없고 `And`가 `Or`보다 먼저 묶이기 때문에, 조건을 이어 붙이면 의도와 다른 쿼리가 만들어졌습니다.

```java
// 예시 코드
// 의도: (name LIKE ? OR userId LIKE ?) AND gender = ?
// 실제: name LIKE ? OR (userId LIKE ? AND gender = ?)
List<Member> findByNameContainingOrUserIdContainingAndGender(String name, String userId, String gender);
```

이 문제를 계기로 ORM에서 복잡한 조건의 쿼리를 작성하는 방법을 따로 찾아보게 되었습니다.

### 8-3. 세미나 운영

- "계획성이 부족하다"는 피드백을 받은 뒤, 17주 일정표를 만들어 주차별로 진행 상황을 관리했습니다.
- 계획상으로는 10월 말 마무리 예정이었지만, 11월 중간 보고 이후 피드백 반영과 마무리 작업이 12월 초까지 이어졌습니다.
- 중간 보고 때 함께 짚었던 브라우저 로컬 시간과 서버 UTC 시간 처리, 권한 없는 요청에 대한 점검, 통합 테스트는 계속 점검해야 할 항목으로 정리했습니다.

<br>

## 9. 결과

<p align="center"><img src="docs/images/demo-main.png" alt="최종 발표 메인 페이지 시연 화면" width="760"></p>

2024년 12월 초 최종 발표에서 개편된 아티니어 사이트를 페이지별로 시연했습니다.

- 기존 PHP 사이트의 메뉴 구성과 페이지별 기능을 유지한 채 **Spring Boot · Spring Security · Spring Data JPA · Thymeleaf · MySQL** 기반으로 전환했습니다.
- 여름방학에 자바 기초부터 시작한 4명이 약 5개월 동안 **학습 → 설계 → 개발 → 피드백 반영**까지 실제 서비스 개발의 전 과정을 경험했습니다.

### 새로 추가 · 개선된 기능

| 영역 | 추가 · 개선된 기능 |
| :-- | :-- |
| 메인 | 텍스트 애니메이션, 반응형 헤더, 캘린더 · 주요 활동 섹션 |
| ABOUT | 동아리 소개 페이지 신설 (인사말, 학습 / 행사) |
| 회원 | 실시간 중복 · 형식 검사, 도로명주소 API, 비밀번호 보기, Cloudflare Turnstile 봇 차단, 이메일 인증 계정 찾기, 회원 탈퇴 |
| 관리자 | 회원 검색 · 필터 · 정렬 · 수정, 일정 · 배너 관리 |
| 마이페이지 | 회원 정보 수정, 작성한 글 · 댓글 모아 보기 |
| 게시판 | 검색, 카드형 프로젝트 게시판, 첨부 파일 다운로드, 에디터 이미지 삽입, 첨부 파일 모달 |
| 방명록 | 이름 · 비밀번호로 글쓰기, 비밀번호 확인 후 수정 · 삭제, 회원 전용 댓글 |

### 추후 계획

| | |
| :-- | :-- |
| 🗄️ DB 구조 개선 | 🎨 UI 개선 |
| 🔌 REST API 적용 | ☕ 자바 서블릿 학습 |
| 📚 LMS 학습 체계 구축 | 🚀 배포 |

11월 중간 보고에서 나온 SNS 로그인(OAuth) 도입도 추후 검토할 과제로 정리했습니다.

<br>

## 10. 감사의 말

여름방학 스프링 강의부터 세미나 일정 수립, 그리고 12월 최종 발표까지 저희 팀을 이끌어 주신 아티니어 졸업생 [@hyeonji0409](https://github.com/hyeonji0409) 님과, 스터디를 이끌며 든든한 버팀목이 되어 주신 [@toranzam](https://github.com/toranzam) 님께 진심으로 감사드립니다.
<br>
주차별 계획을 세우고 개편 작업을 끝까지 완주할 수 있었던 것은 두 분이 이끌어 주신 덕분입니다.

중간 보고마다 귀한 피드백을 주신 아티니어 운영진과 동아리원 여러분께도 감사드립니다.

<br>

<div align="center">

**ARTINEER** · Artist + Engineer

<sub>2024 하반기 아티니어 웹개발 세미나 — [@githings](https://github.com/githings) · [@yeon0322](https://github.com/yeon0322) · [@chacha022](https://github.com/chacha022) · [@dhoyaj](https://github.com/dhoyaj)</sub>

</div>
