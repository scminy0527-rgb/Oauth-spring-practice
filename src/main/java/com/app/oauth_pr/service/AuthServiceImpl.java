package com.app.oauth_pr.service;

import com.app.oauth_pr.domain.dto.JwtTokenDTO;
import com.app.oauth_pr.domain.dto.MemberDTO;
import com.app.oauth_pr.domain.dto.MemberLoginRequestDTO;
import com.app.oauth_pr.exception.MemberException;
import com.app.oauth_pr.repository.MemberDAO;
import com.app.oauth_pr.util.JwtKeyUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ClaimsBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
@Transactional(rollbackFor = {Exception.class})
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final MemberDAO memberDAO;
    private final PasswordEncoder passwordEncoder;
    private final JwtKeyUtil jwtKeyUtil;

    //    회원 로그인 서비스
    @Override
    public JwtTokenDTO login(MemberLoginRequestDTO memberLoginRequestDTO) {
//        화면으로 부터 로그인 요청값 (DTO) 받기
        Long id = 0L;
        String memberEmail = memberLoginRequestDTO.getMemberEmail();
        String memberPassword = memberLoginRequestDTO.getMemberPassword();
        String encodedPassword = null, exceptionMessage = "로그인 실패, 이메일 혹은 비밀번호를 확인해주세요";
        String accessToken = null,  refreshToken = null;
        boolean isPasswordValid = false;
        Map<String, Object> claims = new HashMap<>();

//        요청값 중 이메일을 토대로 유저 정보 불러오는 쿼리 실행
        MemberDTO  memberDTO = memberDAO.findByMemberEmail(memberEmail)
                .orElseThrow(() -> {
                    throw new MemberException(
                            "로그인 실패, 이메일 혹은 비밀번호를 확인해주세요"
                            , HttpStatus.BAD_REQUEST);
                });

        encodedPassword = memberDTO.getMemberPassword();

//        불러온 유저 정보 내 인코딩 된 비번과 입력한 비번을 passwordEncoder.matches 매서드
//        통해서 검증
        isPasswordValid = passwordEncoder.matches(memberPassword, encodedPassword);
        if (!isPasswordValid) {
            throw new MemberException(exceptionMessage, HttpStatus.BAD_REQUEST);
        }

//        비밀번호 까지 검증 완료 (키 제작 위한 것 넘기기)
        id = memberDTO.getId();
        memberEmail = memberDTO.getMemberEmail();
        claims.put("memberEmail", memberEmail);
        claims.put("id", id);

//        검증 실패 하면 실패 메세지 반환

//        검증 성공 하면 토큰값 반환(실제로는 쿠키에 넣어야 함)
        accessToken = jwtKeyUtil.generateAccessToken(claims);
        refreshToken = jwtKeyUtil.generateRefreshToken(claims);

        JwtTokenDTO  jwtTokenDTO = new JwtTokenDTO(accessToken, refreshToken);

        return jwtTokenDTO;
//        임시적 테스트 (로그인 여부 확인 하는게 맞는지)
    }
}
