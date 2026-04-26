package com.app.oauth_pr.api;

import com.app.oauth_pr.domain.dto.ApiResponseDTO;
import com.app.oauth_pr.domain.dto.JwtTokenDTO;
import com.app.oauth_pr.domain.dto.MemberLoginRequestDTO;
import com.app.oauth_pr.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthAPI {

    private final AuthService authService;

//    로그인 하는 서비스
    @PostMapping("/login")
    public ResponseEntity<ApiResponseDTO> login(@RequestBody MemberLoginRequestDTO memberLoginRequestDTO) {
        JwtTokenDTO jwtTokenDTO = authService.login(memberLoginRequestDTO);
        String accessToken = jwtTokenDTO.getAccessToken();
        String refreshToken = jwtTokenDTO.getRefreshToken();

//        쿠키 굽기
        ResponseCookie accessCookie = ResponseCookie
                .from("accessToken", accessToken)
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(3600)
                .sameSite("Lax")
                .build();

        ResponseCookie refreshCookie = ResponseCookie
                .from("refreshToken", refreshToken)
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(10800)
                .sameSite("Lax")
                .build();

//        헤더에 쿠키를 심어서 응답 반환
        return ResponseEntity
                .status(HttpStatus.OK)
                .header(HttpHeaders.SET_COOKIE, accessCookie.toString())
                .header(HttpHeaders.SET_COOKIE, refreshCookie.toString())
                .body(ApiResponseDTO.of(true, "로그인 성공"));
    }
}
