package com.cos.photogramstart.web;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.cos.photogramstart.domain.user.User;
import com.cos.photogramstart.handler.ex.CustomValidationException;
import com.cos.photogramstart.service.AuthService;
import com.cos.photogramstart.web.dto.auth.SignupDto;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

// 1. IoC에 등록
// 2. 파일을 리턴하는 컨트롤러
@Controller
// final과 같이 초기화가 필수적으로 필요한 자원들에 대해 생성자를 만들어 줌(final 필드를 DI할 때 사용)
@RequiredArgsConstructor
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private final AuthService authService;
    // public AuthController(AuthService authService) {
    // this.authService = authService;
    // }


    @GetMapping("/auth/signin")
    public String signinForm() {
        return "auth/signin";
    }


    @GetMapping("/auth/signup")
    public String signupForm() {
        return "auth/signup";
    }


    // @ResponseBody : @Controller 이지만 리턴 타입 앞에 @ResponsBody가 앞에 붙어있으면 데이터를 응답함, 하지만 이러면 성공시 파일을 return 하지 못함

    // 회원가입버튼 -> auth/signup -> auth/signin
    @PostMapping("/auth/signup")
    // BindingResult : SignupDto를 Validation 하는 과정에서 발생하는 오류들을 BindingResult에서 다 받음
    public String signup(@Valid SignupDto signupDto, BindingResult bindingResult) {
        log.info(signupDto.toString());

        // Signupdto -> User
        User user = signupDto.toEntity();
        log.info(user.toString());
        User userEntity = authService.회원가입(user);
        log.info(userEntity.toString());

        // 회원가입이 완료되면 로그인 페이지로
        return "auth/signin";
    }
}
