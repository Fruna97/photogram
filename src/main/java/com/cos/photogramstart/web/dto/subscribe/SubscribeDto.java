package com.cos.photogramstart.web.dto.subscribe;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
// 구독정보를 보기위한 Dto
public class SubscribeDto {
    // 구독(취소)하기 할 때 id 필요함
    private int id;
    private String username;
    private String profileImageUrl;
    // Integer로 한 이유? : int로 하면 MariaDB 에서 true 값을 리턴을 못받음 => ????? 무슨말이징
    // 일단 해보니까 int로 해도 받아지긴 한다
    private int subscribeState;
    private int equalUserState;
}
