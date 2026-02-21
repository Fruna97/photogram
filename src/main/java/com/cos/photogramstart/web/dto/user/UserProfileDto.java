package com.cos.photogramstart.web.dto.user;

import com.cos.photogramstart.domain.user.User;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserProfileDto {
    // jstl에서 변수명 앞에 is가 붙으면 뭔가 파싱이 제대로 안됨
    // private boolean isPageOwner;
    private boolean pageOwner;
    private int imageCount;
    private boolean subscribeState;
    private int subscribeCount;
    private User user;
}
