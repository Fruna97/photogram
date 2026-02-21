package com.cos.photogramstart.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cos.photogramstart.domain.user.User;
import com.cos.photogramstart.domain.user.UserRepository;

import lombok.RequiredArgsConstructor;

// 1. IoC에 등록
// 2. 트랜잭션 관리
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    // SecurityConfig의 @Bean으로 등록된 BCryptPasswordEncoder를 자동으로 주입 받음
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    // 이 함수가 실행되고 종룔될 때 까지 트랜잭션 관리를 해줌
    // Write(Insert, Update, Delete) 작업을 할 때 걸어줌
    @Transactional
    // 회원가입 진행
    public User 회원가입(User user) {

        // 사용자의 비밀번호를 암호화
        String rawPassword = user.getPassword();
        String encPassword = bCryptPasswordEncoder.encode(rawPassword);
        user.setPassword(encPassword);
        
        user.setRole("ROLE_USER");

        // save를 실행하면 데이터베이스로 부터 받은 Entity를 반환해 줌
        // 이를 확인함으로써 데이터베이스에 정상적으로 삽입이 되었는지 확인할 수 있음
        User userEntity = userRepository.save(user);
        
        return userEntity;
    }
}
