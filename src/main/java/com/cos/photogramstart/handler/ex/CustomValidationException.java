package com.cos.photogramstart.handler.ex;

import java.util.Map;

public class CustomValidationException extends RuntimeException {

    // JVM이 객체를 구분할 때 사용, 지금 우리에게 중요한 내용은 아님
    private static final long serialVersionUID = 1L;
    
    // errorMap을 전달 받기위해 RuntimeException을 상속받는 커스텀 Exception을 만듦
    private Map<String, String> errorMap;

    public CustomValidationException(String message, Map<String, String> errorMap) {
        // RuntimeException을 보면 message를 쭉 부모에게 넘겨줌
        // 최종적으로 Throwable이 받고 거기에 getMessage가 있음
        // 부모에게 message를 넘겨줌으로써 getMessage를 사용할 수 있음
        super(message);
        this.errorMap = errorMap;
    }

    public Map<String, String> getErrorMap() {
        return errorMap;
    }
}
