package com.cos.photogramstart.handler.aop;

import java.util.Map;
import java.util.HashMap;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;

import com.cos.photogramstart.handler.ex.CustomValidationApiException;
import com.cos.photogramstart.handler.ex.CustomValidationException;

// RestController, Controller, Service, Configuration 등 이런 것들은 Componenet를 상속해서 만들어진 것
// 위의 것들에 해당하지는 않지만 메모리에 띄우고 싶을 때 @Component로 띄우면 됨
@Component
@Aspect
// Advice : 공통기능
public class ValidationAdvice {

    // @Before : 어떤 함수가 실행하기 직전에 실행
    // @After : 어떤 함수를 실행한 직후에 실행
    // @Around : 어떤 함수의 직전 및 직후에 관여
    // execution() : 어떤 함수에 관여?, execution([접근제어자] 반환타입 패키지.패키지.패키지.패키지.클래스.메소드(인자))
    @Around("execution(* com.cos.photogramstart.web.api.*Controller.*(..))")
    // proceedingJoinPoint : 해당 함수의 모든 곳에 접근할 수 있음
    public Object apiAdvice(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {

        System.out.println("============web api 컨트롤러============");

        // 해당 함수보다 먼저실행
        Object[] args = proceedingJoinPoint.getArgs();
        for (Object arg : args) {
            // paraemter들을 모두 불러와서 Validation 검사를 하는 함수인지 확인
            if (arg instanceof BindingResult) {
                BindingResult bindingResult = (BindingResult) arg;

                if (bindingResult.hasErrors()) {
                    Map<String, String> errorMap = new HashMap<>();
                    for (FieldError fieldError : bindingResult.getFieldErrors()) {
                        errorMap.put(fieldError.getField(), fieldError.getDefaultMessage());
                    }
                    throw new CustomValidationApiException("유효성 검사 실패함", errorMap);
                }
            }
        }

        // proceed() : 그 함수로 다시 돌아가라 (이때 실행됨)
        return proceedingJoinPoint.proceed();
    }

    @Around("execution(* com.cos.photogramstart.web.*Controller.*(..))")
    public Object advice(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {

        System.out.println("============web 컨트롤러============");
        Object[] args = proceedingJoinPoint.getArgs();
        for (Object arg : args) {
            if (arg instanceof BindingResult) {
                BindingResult bindingResult = (BindingResult) arg;

                if (bindingResult.hasErrors()) {
                    Map<String, String> errorMap = new HashMap<>();
                    for (FieldError fieldError : bindingResult.getFieldErrors()) {
                        errorMap.put(fieldError.getField(), fieldError.getDefaultMessage());
                    }
                    throw new CustomValidationException("유효성 검사 실패함", errorMap);
                }
            }
        }

        return proceedingJoinPoint.proceed();
    }
}
