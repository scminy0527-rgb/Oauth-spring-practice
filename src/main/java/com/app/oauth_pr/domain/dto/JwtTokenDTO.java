package com.app.oauth_pr.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JwtTokenDTO {
    private String accessToken;
    private String refreshToken;

    public static JwtTokenDTO factory(String accessToken, String refreshToken) {
        return new JwtTokenDTO(accessToken, refreshToken);
    }
}
