package com.cos.photogramstart.web.api;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.cos.photogramstart.config.auth.PrincipalDetails;
import com.cos.photogramstart.domain.user.User;
import com.cos.photogramstart.handler.ex.CustomValidationApiException;
import com.cos.photogramstart.service.SubscribeService;
import com.cos.photogramstart.service.UserService;
import com.cos.photogramstart.web.dto.CMRespDto;
import com.cos.photogramstart.web.dto.subscribe.SubscribeDto;
import com.cos.photogramstart.web.dto.user.UserUpdateDto;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequiredArgsConstructor
public class UserApiController {

    private final UserService userService;
    private final SubscribeService subscribeService;

    @PutMapping("/api/user/{principalId}/profileImageUrl")
    // MultipartFile : 전달 받을 때 file type의 input 태그의 name 값을 변수명으로 지정해줘야 받음!
    public ResponseEntity<?> profileImageUrlUpdate(@PathVariable int principalId, MultipartFile profileImageFile,
            @AuthenticationPrincipal PrincipalDetails principalDetails) {
        User userEntity = userService.회원프로필사진변경(principalId, profileImageFile);
        // 세션 변경
        principalDetails.setUser(userEntity);
        return new ResponseEntity<>(new CMRespDto<>(1, "프로필사진변경 성공", null), HttpStatus.OK);
    }

    // 1번이 subscribe하고 있는 것들 요청
    @GetMapping("/api/user/{pageUserId}/subscribe")
    public ResponseEntity<?> subscribeList(@PathVariable int pageUserId,
            @AuthenticationPrincipal PrincipalDetails principalDetails) {
        List<SubscribeDto> SubscribeDtoList = subscribeService.구독리스트(principalDetails.getUser().getId(), pageUserId);
        return new ResponseEntity<>(new CMRespDto<>(1, "구독자 정보 리스트 불러오기 성공", SubscribeDtoList), HttpStatus.OK);
    }

    @PutMapping("/api/user/{id}")
    public CMRespDto<?> update(
            @PathVariable int id,
            @Valid UserUpdateDto userUpdateDto,
            // 위치 중요 : 꼭 @Valid 의 다음 Parameter에 적어야 함
            BindingResult bindingResult,
            @AuthenticationPrincipal PrincipalDetails principalDetails) {

        User userEntity = userService.회원수정(id, userUpdateDto.toEntity());
        // 세션정보도 변경시켜서 사용자에게 보이는 화면의 정보(.jsp)도 변경시켜 줘야함
        principalDetails.setUser(userEntity);
        // 응답시에 userEntity의 모든 getter 함수가 호출되고 JSON으로 파싱하여 응답
        // 파싱할 때 또한 User와 Image간의 무한참조가 일어남
        // User의 @JsonIgnoreProperties를 통해 막아줄 수있다
        return new CMRespDto<>(1, "회원수정완료", userEntity);
    }
}
