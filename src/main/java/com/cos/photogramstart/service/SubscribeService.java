package com.cos.photogramstart.service;

import java.util.List;

import org.qlrm.mapper.JpaResultMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cos.photogramstart.domain.subscribe.SubscribeRepository;
import com.cos.photogramstart.handler.ex.CustomApiException;
import com.cos.photogramstart.web.dto.subscribe.SubscribeDto;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class SubscribeService {

    private final SubscribeRepository subscribeRepository;
    // Repository는 EntityManer를 구현해서 만들어져 있는 구현체
    private final EntityManager entityManager;

    @Transactional
    public List<SubscribeDto> 구독리스트(int principalId, int pageUserId) {

        // 쿼리 준비
        // 여기(Service)에서 직접 native query를 짜야함
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("SELECT u.id, u.username, u.profileImageUrl, ");
        stringBuffer.append("IF ((SELECT 1 FROM subscribe WHERE fromUserId = ? AND toUserId = u.id), 1, 0) subscribeState, ");
        stringBuffer.append("IF ((? = u.id), 1, 0) equalUserState ");
        stringBuffer.append("FROM `user` u INNER JOIN subscribe s ");
        stringBuffer.append("ON u.id = s.toUserId ");
        // 주의 : 세미콜론 첨부하면 안됨
        stringBuffer.append("WHERE s.fromUserId = ? ");

        // 물음표 1 principalId
        // 물음표 2 principalId
        // 물음표 3 pageUserId

        // 쿼리 완성
        Query query = entityManager.createNativeQuery(stringBuffer.toString())
                .setParameter(1, principalId)
                .setParameter(2, principalId)
                .setParameter(3, pageUserId);
        
        // 쿼리 실행
        // JpaResultMapper : qlrm 라이브러리의 클래스임
        // qlrm (라이브러리) : 데이터베이스에서 반환한 결과를 자바 클래스에 매핑해주는 라이브러리
        // 임의로 만든 DTO에 데이터베이스 결과를 매핑할 수 있다!
        JpaResultMapper jpaResultMapper = new JpaResultMapper();
        // list : 여러건 반환, uniqueResult : 한건 반환
        List<SubscribeDto> subscribeDtos = jpaResultMapper.list(query, SubscribeDto.class);

        return subscribeDtos;
    }

    @Transactional
    public void 구독하기(int fromUserId, int toUserId) {
        try {
            // subscribeRepository.save()
            // Subscribe 클래스를 보면 User를 담고있음
            // 이를 구현하려면 findById를 하고, 담고 등등 해야하는데 복잡함
            // 따라서 NativeQuery를 통해 구현
            subscribeRepository.mSubscribe(fromUserId, toUserId);
        } catch (Exception e) {
            throw new CustomApiException("이미 구독을 하였습니다.");
        }

    }

    @Transactional
    public void 구독취소하기(int fromUserId, int toUserId) {
        // 여기서 함수명이 m으로 시작하는 거 : 내가 만들었다 라는 것의 약어
        subscribeRepository.mUnSubscribe(fromUserId, toUserId);
    }
}
