package com.app.oauth_pr.service;

import com.app.oauth_pr.domain.dto.ApiResponseDTO;
import com.app.oauth_pr.domain.dto.MemberJoinRequestDTO;
import com.app.oauth_pr.domain.vo.MemberVO;
import com.app.oauth_pr.domain.vo.SocialMemberVO;
import com.app.oauth_pr.exception.MemberException;
import com.app.oauth_pr.mapper.MemberMapper;
import com.app.oauth_pr.repository.MemberDAO;
import com.app.oauth_pr.repository.SocialMemberDAO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
@Transactional(rollbackFor = {Exception.class})
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

    private final MemberDAO memberDAO;
    private final PasswordEncoder passwordEncoder;
    private final SocialMemberDAO socialMemberDAO;

    //    전통적인 회원가입을 담당하는 서비스 (소셜 x)
    @Override
    public Map<String, Object> join(MemberJoinRequestDTO memberJoinRequestDTO) {
        Map<String, Object> result = new HashMap<>();
//        이메일이 중복 이메일 인지 검사 필요
        if(memberDAO.existByMemberEmail(memberJoinRequestDTO.getMemberEmail()) != 0){
            throw new MemberException("이메일이 중복됩니다.", HttpStatus.BAD_REQUEST);
        }

//        비밀번호 인코딩 후에 memberVO 에 변경 필요
        memberJoinRequestDTO.setMemberPassword(
                passwordEncoder.encode(memberJoinRequestDTO.getMemberPassword())
        );

//        member table 및 social member table 에 동시에 각각 데이터 집어 넣어줘야 함
        MemberVO  memberVO = MemberVO.from(memberJoinRequestDTO);
        SocialMemberVO  socialMemberVO = SocialMemberVO.from(memberJoinRequestDTO);

        memberDAO.save(memberVO);
        socialMemberVO.setMemberId(memberVO.getId());
        socialMemberDAO.save(socialMemberVO);

//        claim 형태로 키 밸류 형태로 결과를 전달해주는게 좋긴 함
        result.put("success", true);
        result.put("message", "회원가입 성공");

//        회원가입 결과 전달 해줘야 함
        return result;
    }
}
