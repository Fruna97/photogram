package com.cos.photogramstart.web.dto.auth;

import com.cos.photogramstart.domain.user.User;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

// Data Trans Object
// 통신할 때 필요한 데이터를 담아두는 오브젝트

// Getter, Setter
@Data
public class SignupDto {

    // Controller의 @Valid와
    // 하기의 Validation Annotation들을 통해 전처리를 할 수 있음 
    @Size(min = 3, max = 20)
    @NotBlank
    private String username;
    @NotBlank
    private String password;
    @NotBlank
    private String email;
    @NotBlank
    private String name;

    public User toEntity() {
        return User.builder()
            .username(username)
            .password(password)
            .email(email)
            .name(name)
            .build();
    }
}
