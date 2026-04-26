package com.app.oauth_pr.mapper;

import com.app.oauth_pr.domain.dto.MemberDTO;
import com.app.oauth_pr.domain.vo.MemberVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MemberMapper {
//    유저 전통 회원가입 시 member 테이블에 정보 넣는 쿼리
    public void insert(MemberVO memberVO);

//    멤버 이메일 중복 여부 확인 위한것
//    중복 이라면 0 초과 한 숫자, 아니라면 0
    public int existByMemberEmail(String memberEmail);

//    이메일 토대로 해서 해당 멤버의 정보 불러오기
    public MemberDTO selectByMemberEmail(String memberEmail);
}
