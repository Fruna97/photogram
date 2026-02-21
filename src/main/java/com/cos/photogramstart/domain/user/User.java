package com.cos.photogramstart.domain.user;

import java.time.LocalDateTime;
import java.util.List;

import com.cos.photogramstart.domain.image.Image;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// JPA - Java Persistance API
// Java로 데이터를 영구적으로 저장(DB)할 수 있는 API를 제공

// dto를 기반으로 엔티티 클래스를 만들기 위한 빌더 패턴
@Builder
// 전체, 빈 생성자
@AllArgsConstructor
@NoArgsConstructor
// DB에 테이블을 생성해줌
@Entity
@Table(name = "user")
@Data
public class User extends Object {
    @Id
    // 번호 증가 전략을 DB에 맞춤
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // OAuth2 로그인을 위해 길이제한 늘이기
    @Column(length = 100, unique = true)
    private String username;
    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String name;
    // 웹사이트
    private String website; 
    // 자기 소개
    private String bio; 
    @Column(nullable = false)
    private String email;
    private String phone;
    private String gender;

    // 사진 url
    private String profileImageUrl;
    // 권한
    private String role;

    // DB에서 Default로 필요한 생성시간
    private LocalDateTime createDate;

    // mappedBy의 의미
    // 1. 나는 연관관계의 주인이 아니다, 그러므로 테이블에 컬럼을 만들지마
    // 2. User를 Select할 때 해당 User id로 등록된 image들을 다 가져와
    // fetch = FetchType.LAZY : User를 Select할 때 해당 User id로 등록된 image들을 가져오지마 - 대신 images 안의 객체가 호출될 때 (ex. getImages().get(0)) 가져와
    // fetch = FetchType.EAGER : User를 Select할 때 해당 User id로 등록된 image들을 전부 Join해서 가져와
    // @OneToMany : LAZY (default), @ManyToOne : EAGER (default)
    // 이러한 방법을 양방향 매핑이라고 함!
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    // Image 오브젝트 내부에 있는 user를 파싱하는 것을 막아줌 (무시)
    // 하지만, Image 오브젝트를 직접 파싱할 때에는 user를 파싱함
    @JsonIgnoreProperties({"user"})
    private List<Image> images;

    // DB에 값이 삽입되기 직전에 실행되도록 하는
    @PrePersist
    public void createDate() {
        this.createDate = LocalDateTime.now();
    }


    @Override
    public String toString() {
        return "{" +
            " id='" + getId() + "'" +
            ", username='" + getUsername() + "'" +
            ", password='" + getPassword() + "'" +
            ", name='" + getName() + "'" +
            ", website='" + getWebsite() + "'" +
            ", bio='" + getBio() + "'" +
            ", email='" + getEmail() + "'" +
            ", phone='" + getPhone() + "'" +
            ", gender='" + getGender() + "'" +
            ", profileImageUrl='" + getProfileImageUrl() + "'" +
            ", role='" + getRole() + "'" +
            ", createDate='" + getCreateDate() + "'" +
            // ", images='" + getImages() + "'" +
            "}";
    }
    
}
