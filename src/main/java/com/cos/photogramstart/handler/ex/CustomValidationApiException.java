package com.cos.photogramstart.handler.ex;

import java.util.Map;

// ExceptionHandler에서 signin의 예외 사항과 다르게 처리하기 위해 하나 더 만듦
public class CustomValidationApiException extends RuntimeException {

    private static final long serialVersionUID = 1L;
    
    private Map<String, String> errorMap;

    public CustomValidationApiException(String message, Map<String, String> errorMap) {
        super(message);
        this.errorMap = errorMap;
    }

    public CustomValidationApiException(String message) {
        super(message);
    }

    public Map<String, String> getErrorMap() {
        return errorMap;
    }
}
