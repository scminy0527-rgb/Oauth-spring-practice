package com.app.oauth_pr.service;

import com.app.oauth_pr.domain.dto.*;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import java.util.Map;
import java.util.Objects;

@SpringBootTest
@Slf4j
public class MemberServiceTest {
    @Autowired
    MemberService memberService;

    @Autowired
    AuthService authService;

    @Test
    public void joinTest(){
        MemberJoinRequestDTO memberJoinRequestDTO = new MemberJoinRequestDTO();
        memberJoinRequestDTO.setMemberEmail("1173316@gmail.com");
        memberJoinRequestDTO.setMemberName("lee");
        memberJoinRequestDTO.setMemberPassword("test123!@#");
        memberJoinRequestDTO.setMemberNickname("1달러 아저씨");

        Map<String, Object> result = memberService.join(memberJoinRequestDTO);
        log.info("result:{}",result);
    }

//    로그인 테스트
    @Test
    public void loginTest(){
        MemberLoginRequestDTO memberLoginRequestDTO = new MemberLoginRequestDTO();
        memberLoginRequestDTO.setMemberEmail("test123@gmail.com");
        memberLoginRequestDTO.setMemberPassword("test123!@#");

        JwtTokenDTO jwtTokenDTO = authService.login(memberLoginRequestDTO);
        log.info("로그인 성공: {}",jwtTokenDTO);
    }
}
