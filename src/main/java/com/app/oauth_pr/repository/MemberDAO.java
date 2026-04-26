package com.app.oauth_pr.repository;

import com.app.oauth_pr.domain.dto.MemberDTO;
import com.app.oauth_pr.domain.vo.MemberVO;
import com.app.oauth_pr.domain.vo.SocialMemberVO;
import com.app.oauth_pr.mapper.MemberMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class MemberDAO {
    private final MemberMapper memberMapper;

//    유저 회원가입(전통 회원가입 용 테이블)
    public void save(MemberVO memberVO){
        memberMapper.insert(memberVO);
    }

//    유저 회원가입 시 이메일 중복 확인하기 위한 쿼리
    public int existByMemberEmail(String memberEmail){
        return memberMapper.existByMemberEmail(memberEmail);
    }

//    이메일 토대로 해서 해당 멤버의 정보 불러오기
    public Optional<MemberDTO> findByMemberEmail(String memberEmail){
        MemberDTO memberDTO = memberMapper.selectByMemberEmail(memberEmail);
        return Optional.ofNullable(memberDTO);
    }
}
