package com.app.oauth_pr.domain.dto;

import lombok.Data;
import org.springframework.stereotype.Component;

// 전통적인 이메일, 비밀번호 회원가입 시 사용하는 DTO
@Component
@Data
public class MemberJoinRequestDTO {
    private String memberEmail;
    private String memberPassword;
    private String memberPicture;
    private String memberName;
    private String memberNickname;
}
