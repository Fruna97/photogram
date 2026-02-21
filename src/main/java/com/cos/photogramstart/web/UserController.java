package com.cos.photogramstart.web;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.cos.photogramstart.config.auth.PrincipalDetails;
import com.cos.photogramstart.service.UserService;
import com.cos.photogramstart.web.dto.user.UserProfileDto;

import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
@Controller
public class UserController {

    private final UserService userService;

    @GetMapping("/user/{pageUserId}")
    public String profile(@PathVariable int pageUserId, Model model, @AuthenticationPrincipal PrincipalDetails principalDetails) {
        UserProfileDto userProfileDto = userService.회원프로필(pageUserId, principalDetails.getUser().getId());
        model.addAttribute("userProfileDto", userProfileDto);
        
        return "user/profile";
    }
    
    @GetMapping("/user/{id}/update")
    public String update(@PathVariable int id, @AuthenticationPrincipal PrincipalDetails principalDetails/* , Model model */) {
        
        // 참고 : 아래 두개도 무한참조 일어남
        // 1. 추천
        // System.out.println("세션 정보 : " + principalDetails.getUser());
        
        // 2. 극혐
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        PrincipalDetails mPrincipalDetails = (PrincipalDetails) authentication.getPrincipal();
        // System.out.println("직접 찾은 세션 정보 : " + mPrincipalDetails.getUser());


        // model 객체는 Controller에서 생성한 데이터를 담아서 View로 전달함
        // header.jsp의 10 ~ 12 코드를 통해 모델로 안넘겨도 됨
        // model.addAttribute("principal", principalDetails.getUser());
        return "user/update";
    }
}
