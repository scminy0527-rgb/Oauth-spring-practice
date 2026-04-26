package com.app.oauth_pr.api;

import com.app.oauth_pr.domain.dto.ApiResponseDTO;
import com.app.oauth_pr.domain.dto.MemberJoinRequestDTO;
import com.app.oauth_pr.domain.vo.MemberVO;
import com.app.oauth_pr.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberAPI {

    private final MemberService memberService;

//    회원가입 요청을 처리하는 매서드
    @PostMapping("/join")
    public ResponseEntity<ApiResponseDTO> join(MemberJoinRequestDTO memberJoinRequestDTO){
//        회원가입 처리 서비스
        Map<String, Object> result = memberService.join(memberJoinRequestDTO);
        boolean success = (boolean) result.get("success");
        String message = (String) result.get("message");

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponseDTO.of(success, message));

    }
}
