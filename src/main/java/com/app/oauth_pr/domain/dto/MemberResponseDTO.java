package com.app.oauth_pr.domain.dto;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class MemberResponseDTO {
    private Long id;
    private String memberEmail;
    private String memberPicture;
    private String memberName;
    private String memberNickname;
    private Long socialMemberId;
    private String socialMemberProviderId;
    private String socialMemberProvider;
}
