package com.cos.photogramstart.domain.user;

import org.springframework.data.jpa.repository.JpaRepository;

// Annotation이 없어도 JpaRepository를 상속하면 IoC 등록이 자동으로 된다.
public interface UserRepository extends JpaRepository<User, Integer> {
    // JPA Query Creation (JPA named query) : 정해진 형식의 코드를 통해 간단한 쿼리를 실행해 줌
    User findByUsername(String username);
}
