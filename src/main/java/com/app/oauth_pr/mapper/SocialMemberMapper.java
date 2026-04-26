package com.app.oauth_pr.mapper;

import com.app.oauth_pr.domain.vo.SocialMemberVO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SocialMemberMapper {
    public void insert(SocialMemberVO socialMemberVO);
}
