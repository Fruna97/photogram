package com.cos.photogramstart.config.oauth;

import java.util.Map;
import java.util.UUID;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import com.cos.photogramstart.config.auth.PrincipalDetails;
import com.cos.photogramstart.domain.user.User;
import com.cos.photogramstart.domain.user.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class OAuth2DetailsService extends DefaultOAuth2UserService {

    private final UserRepository userRepository;
    // 강사님은 OAuth2DetailsService 클래스가 SecurityConfig보다 먼저 떠서 오류가 발생한다고 하셨음
    // 내생각은 해당 클래스 두개가 서로를 의존주입을 하기 때문에, 두개중 어느 하나가 먼저 등록되어도 상대의 객체가 등록이 안돼있으니까 오류가 발생한다고 생각함 (circular dependency)
    // private final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        System.out.println("OAuth2 서비스 탐");
        // 응답정보를 통해서 파싱
        OAuth2User oAuth2User = super.loadUser(userRequest);
        // System.out.println(oAuth2User.getAttributes());

        Map<String, Object> userInfo = oAuth2User.getAttributes();
        String username = "facebook_" + (String) userInfo.get("id");
        String password = new BCryptPasswordEncoder().encode(UUID.randomUUID().toString());
        String name = (String) userInfo.get("name");
        String email = (String) userInfo.get("email");

        User userEntity = userRepository.findByUsername(username);
        if (userEntity == null) { // 페이스북 최초 로그인
            User user = User.builder()
            .username(username)
            .password(password)
            .name(name)
            .email(email)
            .role("ROLE_USER")
            .build();

            
            // OAuth2UserDetails를 하나 더 만들어서 return 하면, 현재 세션정보를 가지고오는 코드 (@AuthenticationPrincipal 어쩌구)를 사용하지 못함
            // PrincipalDetails에 OAuth2User를 하나더 implements해서 사용하면 통일되게 사용할 수 있음
            
            // return 하면 해당정보를 세션에 반영
            return new PrincipalDetails(userRepository.save(user), oAuth2User.getAttributes());
        } else {
            return new PrincipalDetails(userEntity, oAuth2User.getAttributes());
        }
    }
    
}
