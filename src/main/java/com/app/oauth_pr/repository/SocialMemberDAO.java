package com.app.oauth_pr.repository;

import com.app.oauth_pr.domain.vo.SocialMemberVO;
import com.app.oauth_pr.mapper.SocialMemberMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class SocialMemberDAO {
    private final SocialMemberMapper socialMemberMapper;

//    유저 회원가입 (소셜 로그인 정보 테이블에 저장)
    public void save(SocialMemberVO socialMemberVO){
        socialMemberMapper.insert(socialMemberVO);
    }
}
