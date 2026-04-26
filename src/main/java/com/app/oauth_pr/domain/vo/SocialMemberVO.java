package com.app.oauth_pr.domain.vo;

import com.app.oauth_pr.domain.dto.MemberJoinRequestDTO;
import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class SocialMemberVO {
    private Long id;
    private String socialMemberProviderId;
    private String socialMemberProvider;
    private Long memberId;

//    정적 팩토리 매서드
    public static SocialMemberVO from(MemberJoinRequestDTO memberJoinRequestDTO) {
        SocialMemberVO socialMemberVO = new SocialMemberVO();
        socialMemberVO.setSocialMemberProvider("local");

//        회원 아이디는 memberVO 를 통해서 먼저 member table 에 insert 되면서 selectKey 로 인해 아이디가 나왔을 때
//        그때 설정해주면 됨
        return socialMemberVO;
    }
}
