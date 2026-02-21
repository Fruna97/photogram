package com.cos.photogramstart.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.resource.PathResourceResolver;


@Configuration
// web 설정 파일
public class WebMvcConfig implements WebMvcConfigurer{

    @Value("${file.path}")
    private String uploadFolder;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        WebMvcConfigurer.super.addResourceHandlers(registry);

        // 초반에 이런거 작성할 때 그렇게까지 깊게 들여다볼 필요는 없음, 복붙해서 쓸 것
        // 다음에 사용할 때 addResourceHandler, addResourceLocations 두개만 수정해주면 됨
        registry
            // jsp 페이지에서 "/upload/**" 이런 주소 패턴이 나오면 발동
            .addResourceHandler("/upload/**")
            // file:////home/fruna/Workspace/Spring/upload/
            .addResourceLocations("file:///" + uploadFolder)
            // 1시간동안 캐싱
            .setCachePeriod(60 * 10 * 6)
            // 발동
            .resourceChain(true)
            // 등록을 해줌
            .addResolver(new PathResourceResolver());
    }
}
