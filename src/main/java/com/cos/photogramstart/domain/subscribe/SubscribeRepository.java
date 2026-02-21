package com.cos.photogramstart.domain.subscribe;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface SubscribeRepository extends JpaRepository<Subscribe, Integer> {
    
    // Native Query를 통해 쿼리문 실행
    // ":변수명"을 통해 함수의 매개변수와 바인딩 할 수 있음
    // nativeQuery = true를 해주어야 쿼리문이 발동을 함
    @Query(value = "INSERT INTO subscribe(fromUserId, toUserId, createDate) VALUES(:fromUserId, :toUserId, now())", nativeQuery = true)
    // @Modifying : DB에 변경을 주는 쿼리에 넣어줘야함(INSERT, DELETE, UPDATE)
    @Modifying
    // int로 반환하면?(요즘은 그냥 Exception으로 처리) : 변경된 행의 개수만큼 리턴 (1건의 삽입이 성공 -> 1 반환), 오류가 발생하면 -1 반환
    void mSubscribe(int fromUserId, int toUserId);

    @Modifying
    @Query(value = "DELETE FROM subscribe WHERE fromUserId=:fromUserId AND toUserId=:toUserId", nativeQuery = true)
    void mUnSubscribe(int fromUserId, int toUserId);

    @Query(value = "SELECT COUNT(*) FROM subscribe WHERE fromUserId = :principalId AND toUserId = :pageUserId", nativeQuery = true)
    int mSubscribeState(int principalId, int pageUserId);

    @Query(value = "SELECT COUNT(*) FROM subscribe WHERE fromUserId = :pageUserId", nativeQuery = true)
    int mSubscribeCount(int pageUserId);

    // 아래와 같은 방식으로 쿼리를 실행하지 못함
    // user u 의 u.id 와 같은 것들은 Subscribe 엔티티에 존재하지 않기 때문
    // 내 마음대로 반환하고 싶은 컬럼들을 가진 새로운 결과값 (테이블이 아닌) 은 JpaRepository에서 제공하는것을 쓰지 못함
    // @Query(value = "SELECT u.id, u.username, u.profileImageUrl, " +
    //     "IF ((SELECT 1 FROM subscribe WHERE fromUserId = 1 AND toUserId = u.id), 1, 0) subscribeState, " +
    //     "IF ((1 = u.id), 1, 0) equalUserState " +
    //     "FROM `user` u INNER JOIN subscribe s  " +
    //     "ON u.id = s.toUserId " +
    //     "WHERE s.fromUserId = 4")
}
