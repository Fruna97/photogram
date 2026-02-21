package com.cos.photogramstart.service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cos.photogramstart.config.auth.PrincipalDetails;
import com.cos.photogramstart.domain.image.Image;
import com.cos.photogramstart.domain.image.ImageRepository;
import com.cos.photogramstart.web.dto.image.ImageUploadDto;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ImageService {
    
    private final ImageRepository imageRepository;

    @Transactional(readOnly = true)
    public List<Image> 인기사진() {
        return imageRepository.mPopular();
    }

    // 영속성 컨텍스트 변경 감지를 해서, 더티체킹, flush(DB반영)
    // readOnly = true : 위의 동작 안함
    @Transactional(readOnly = true)
    public Page<Image> 이미지스토리(int principalId, Pageable pageable) {
        Page<Image> images = imageRepository.mStory(principalId, pageable);

        // images에 좋아요 상태 담기
        images.forEach((image) -> {
            image.setLikeCount(image.getLikes().size());
            
            image.getLikes().forEach((likes) -> {
                // 해당 이미지에 좋아요한 사람들과 현재 로그인한 사람을 비교
                if (likes.getUser().getId() == principalId) {
                    image.setLikeState(true);
                }
            });
        });

        return images;
    }

    // application.yml의 최하단에 적어놓은 value, 만약 path2라고 하면 path2라고 가져오면 됨 (yml의 값을 가져올 수 있다!)
    @Value("${file.path}")
    private String uploadFolder;

    @Transactional
    public void 사진업로드(ImageUploadDto imageUploadDto, PrincipalDetails principalDetails) {
        
        // 고유성이 보당되는 파일명을 위함
        UUID uuid = UUID.randomUUID();
        // getOriginalFilename : 파일명이 1.jpg 이면 "1.jpg"가 들어감
        String imageFileName = uuid + "_" + imageUploadDto.getFile().getOriginalFilename();

        Path imageFilePath = Paths.get(uploadFolder + imageFileName);

        // 통신, I/O 등 -> 예외가 발생할 수 있음
        try {
            Files.write(imageFilePath, imageUploadDto.getFile().getBytes());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // image 테이블에 저장
        Image image = imageUploadDto.toEntity(imageFileName, principalDetails.getUser());
        // Image imageEntity = imageRepository.save(image);
        imageRepository.save(image);

        // Image안 getter들이 다 호출(User가 있음) -> User안 getter들이 다 호출(Images가 있음) -> Image 안 getter들 다 호출(User가 있음) -> 무한참조
        // @Data가 기본적으로 제공하는 toString()을 사용했을 때 업로드 시 오류발생
        // Jpa 사용할 때 이렇게 발생하는 무한참조를 조심해야함
        // System.out.println(imageEntity);
    }
}
