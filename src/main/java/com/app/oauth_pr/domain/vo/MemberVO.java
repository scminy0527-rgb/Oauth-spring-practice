package com.app.oauth_pr.domain.vo;

import com.app.oauth_pr.domain.dto.MemberJoinRequestDTO;
import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class MemberVO {
    private Long id;
    private String memberEmail;
    private String memberPassword;
    private String memberPicture;
    private String memberName;
    private String memberNickname;

//    정적 팩토리 매서드
    public static MemberVO from(MemberJoinRequestDTO memberJoinRequestDTO) {
        MemberVO memberVO = new MemberVO();
        memberVO.setMemberEmail(memberJoinRequestDTO.getMemberEmail());
        memberVO.setMemberPassword(memberJoinRequestDTO.getMemberPassword());
        memberVO.setMemberPicture(
                memberJoinRequestDTO.getMemberPicture() != null
                        ? memberJoinRequestDTO.getMemberPicture()
                        : "/default.jpg"
        );
        memberVO.setMemberName(memberJoinRequestDTO.getMemberName());
        memberVO.setMemberNickname(memberJoinRequestDTO.getMemberNickname());
        return memberVO;
    }
}
