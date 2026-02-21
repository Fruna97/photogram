package com.cos.photogramstart.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.cos.photogramstart.config.oauth.OAuth2DetailsService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Configuration // IoC에 등록
public class SecurityConfig {

    private final OAuth2DetailsService oAuth2DetailsService;

    // SecurityConfig가 IoC에 등록될 때 @Bean을 읽어서 Return된 자원을 IoC가 가지고 있음
    // 이것을 다른 IoC에 등록된 객체들로 주입해 줄 수 있음
    @Bean
    BCryptPasswordEncoder encode() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain configure(HttpSecurity http) throws Exception {
        http
            .csrf((csrf) -> csrf.disable());

        http
            .authorizeHttpRequests(authorizeHttpRequests -> authorizeHttpRequests
                // 해당 URL로 요청되는 접속은 인증이 되어야 함
                .requestMatchers("/", "/user/**", "/image/**", "/subscribe/**", "comment/**, /api/**").authenticated()
                // 그 외의 나머지 URL로 요청되는 접속은 허용
                .anyRequest().permitAll()
            )
            // 인증이 필요한 접속 요청시 formLogin을 함
            .formLogin(formLogin -> formLogin
                // formLogin 페이지 명시, 인증 필요 주소 요청시 이 주소로 낚아챔 (GET)
                .loginPage("/auth/signin")
                // 로그인 요청(POST)을 하면 스프링 시큐리티가 로그인 프로세스 진행
                .loginProcessingUrl("/auth/signin")
                // 인증 성공시 해당 URL로 Redirect
                .defaultSuccessUrl("/")

                // username 대신 다른 변수명을 쓸 수 있음
                // .usernameParameter("uid")
                
                // 인증 성공시 따로 핸들러를 구현해서 내가 원하는 로직을 만들 수 있음
                // .successHandler((request, response, authentication) -> {})

                // 추후 뭐가 있는지 공부해 보면 좋다!
            )
            // form 로그인도 하는데, oauth2 로그인도 할꺼야!
            .oauth2Login(oauth2Login -> oauth2Login
                // oauth2 로그인을 하면 최종응답을 회원정보로 바로 받을 수 있음
                .userInfoEndpoint(userInfoEndpoint -> userInfoEndpoint
                    .userService(oAuth2DetailsService))
            );
            
        return http.build();
    }
}
