package com.app.oauth_pr.domain.dto;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class MemberLoginRequestDTO {
    private String memberEmail;
    private String memberPassword;
}
