package com.cos.photogramstart.domain.likes;

import java.time.LocalDateTime;

import com.cos.photogramstart.domain.image.Image;
import com.cos.photogramstart.domain.user.User;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// 왜 like가 아니라 likes? : LIKE는 SQL문 키워드라 이걸로 테이블이 안만들어짐

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
    name = "likes",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "likes_uk",
            columnNames = {
                "imageId", "userId"
            }
        )
    }
    )
@Data
public class Likes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // 1개의 이미지에는 여러개의 좋아요가 있을 수 있음
    @ManyToOne
    @JoinColumn(name = "imageId")
    private Image image;

    // 1명의 유저는 여러개의 좋아요를 누를 수 있음
    @JsonIgnoreProperties({"images"})
    @ManyToOne
    @JoinColumn(name = "userId")
    private User user;

    private LocalDateTime createDate;

    @PrePersist
    public void createDate() {
        this.createDate = LocalDateTime.now();
    }
}
