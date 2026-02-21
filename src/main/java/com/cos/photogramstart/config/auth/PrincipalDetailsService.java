package com.cos.photogramstart.config.auth;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.cos.photogramstart.domain.user.User;
import com.cos.photogramstart.domain.user.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
// IoC에 등록
@Service
// login process가 진행되면 UserDetailsService가 낚아챔
// 이 프로젝트에선 UserDetailsService를 구현한 PrincipalDetailsService가 대신해서 낚아챈다
public class PrincipalDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    // 우리가 해야할 것은 username이 존재하는지 체크
    // 1. password는 신경을 안써도 됨, Security가 알아서 체킹해줌
    // 2. 리턴이 잘되면 자동으로 UserDetails 타입을 세션으로 만듦 (리턴 후에 UserDetails의 getPassword로 체크 하는 듯)
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User userEntity = userRepository.findByUsername(username);

        if (userEntity == null) {
            return null;
        } else {
            return new PrincipalDetails(userEntity);
        }
    }
}
