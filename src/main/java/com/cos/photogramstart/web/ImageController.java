package com.cos.photogramstart.web;

import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.cos.photogramstart.config.auth.PrincipalDetails;
import com.cos.photogramstart.domain.image.Image;
import com.cos.photogramstart.handler.ex.CustomValidationException;
import com.cos.photogramstart.service.ImageService;
import com.cos.photogramstart.web.dto.image.ImageUploadDto;

import lombok.RequiredArgsConstructor;



@RequiredArgsConstructor
@Controller
public class ImageController {

    private final ImageService imageService;

    // 중괄호로 주소를 두개를 걸 수 있음
    @GetMapping({"/", "/image/story"})
    public String story() {

        return "image/story";
    }
    
    // API 구현한다면 이유가 필요 : 브라우저에서 요청하는게 아니라, 안드로이드, iOS, JavaScript에서 AJAX 요청 등
    // 이경우는 아님
    @GetMapping("/image/popular")
    public String popular(Model model) {

        List<Image> images = imageService.인기사진();
        model.addAttribute("images", images);

        return "image/popular";
    }

    @GetMapping("/image/upload")
    public String upload() {
        return "image/upload";
    }

    @PostMapping("/image")
    public String imageUpload(ImageUploadDto imageUploadDto, @AuthenticationPrincipal PrincipalDetails principalDetails) {

        // ImageUploadDto의 MultipartFile는 @Valid, @NotBlank와 같은 어노테이션으로 체크할 수 없음, 따라서 직접구현
        if (imageUploadDto.getFile().isEmpty()) {
            throw new CustomValidationException("이미지가 첨부되지 않았습니다.", null);
        }

        // 서비스 호출
        imageService.사진업로드(imageUploadDto, principalDetails);
        return "redirect:/user/" + principalDetails.getUser().getId();
    }
    
}
