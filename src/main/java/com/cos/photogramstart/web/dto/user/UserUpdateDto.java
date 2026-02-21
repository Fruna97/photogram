package com.cos.photogramstart.web.dto.user;

import com.cos.photogramstart.domain.user.User;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
// 회원정보 변경을 위한 데이터 전송 객체
// 회원정보 변경창의 유저네임, 이메일을 제외한 모든 것
public class UserUpdateDto {
    @NotBlank
    private String name;
    @NotBlank
    private String password;
    private String website;
    private String bio;
    private String phone;
    private String gender;

    // 필수 값과 아닌 것이 같이 있음
    // 조금 위험함, 코드 수정이 필요할 예정
    public User toEntity() {
        return User.builder()
            // 이름, 패스워드를 기재 안했으면  문제!! Validation 체크 해야함
            .name(name)
            .password(password)
            
            .website(website)
            .bio(bio)
            .phone(phone)
            .gender(gender)
            .build();
    }
}
