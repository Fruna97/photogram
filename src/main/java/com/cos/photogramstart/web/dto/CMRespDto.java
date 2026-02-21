package com.cos.photogramstart.web.dto;

import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
// ControllerExceptionHandler 만을 위한 dto가 아닌 여러가지 Controller에서도 사용하고 싶음
// Generic을 사용함 으로써 errorMap 뿐만 아닌 다른 형식의 응답도 가능
// 응답을 위한 dto를 여러개 만들 필요 없음
// 브라우저와 통신할 때 ResponseEntity를 주고받고 있긴 하지만, 그게 아닐 때에는 이러한 일관된 응답이 필요함
public class CMRespDto<T> {
    // 성공 : 1, 실패 : -1
    private int code;
    private String message;
    // private Map<String, String> errorMap;
    private T data;
}
