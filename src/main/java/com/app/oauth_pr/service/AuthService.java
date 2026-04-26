package com.app.oauth_pr.service;

import com.app.oauth_pr.domain.dto.JwtTokenDTO;
import com.app.oauth_pr.domain.dto.MemberLoginRequestDTO;

public interface AuthService {
//    로그인 요청을 토대로 인증 후 성공 시 유저 정보 반환
    public JwtTokenDTO login(MemberLoginRequestDTO memberLoginRequestDTO);
}
