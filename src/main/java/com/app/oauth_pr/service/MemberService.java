package com.app.oauth_pr.service;

import com.app.oauth_pr.domain.dto.ApiResponseDTO;
import com.app.oauth_pr.domain.dto.MemberJoinRequestDTO;
import com.app.oauth_pr.domain.vo.MemberVO;
import org.springframework.http.ResponseEntity;

import java.util.Map;

public interface MemberService {
    public Map<String, Object> join(MemberJoinRequestDTO memberJoinRequestDTO);
}
