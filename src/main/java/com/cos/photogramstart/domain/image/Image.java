package com.cos.photogramstart.domain.image;

import java.time.LocalDateTime;
import java.util.List;

import com.cos.photogramstart.domain.comment.Comment;
import com.cos.photogramstart.domain.likes.Likes;
import com.cos.photogramstart.domain.user.User;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "image")
@Data
public class Image {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String caption;
    // 사진을 전송받아서 그 사진을 서버의 특정 폴더에 저장
    // DB에 저장된 경로를 INSERT
    private String postImageUrl;

    @JsonIgnoreProperties({"images"})
    @JoinColumn(name = "userId")
    // 이미지를 select하면 조인해서 User 정보를 같이 들고옴
    @ManyToOne(fetch = FetchType.EAGER)
    private User user;

    // 이미지 좋아요
    @JsonIgnoreProperties({"image"})
    @OneToMany(mappedBy = "image")
    private List<Likes> likes;

    // 댓글
    @OrderBy("id DESC")
    @JsonIgnoreProperties({"image"})
    // comment 테이블의 image가 FK임, 그것을 mappedBy에 적어주는 것
    @OneToMany(mappedBy = "image")
    private List<Comment> comments;
    
    private LocalDateTime createDate;

    // DB에 칼럼이 만들어지지 않음
    @Transient
    private boolean likeState;

    @Transient
    private int likeCount;

    @PrePersist
    public void createDate() {
        this.createDate = LocalDateTime.now();
    }

    // 하기의 코드를 통해 오브젝트를 콘솔에 출력할 때 발생하는 무한참조를 해결할 수 있긴 함
    // @Override
    // public String toString() {
    //     return "image [id=" + id + ", caption=" + caption + ",postImageUrl=" + postImageUrl + ", createDate=" + createDate + "]";
    // }
}
