package com.cos.photogramstart.domain.subscribe;



import java.time.LocalDateTime;

import com.cos.photogramstart.domain.user.User;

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

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
    name = "subscribe",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "subscribe_uk",
            columnNames = {
                // 실제 데이터베이스 테이블의 컬럼 명을 적어야 함
                "fromUserId", "toUserId"
            }
        )
    }
    )
@Data
public class Subscribe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // ORM(Object Relation Mapping) : 내가 Object를 만들면 이에 따라 자동으로 Entity를 만들어 줌 (컬럼이름도 자동으로...)
    // @ManyToOne : subscribe와 fromUser, toUser와의 관계가 N : 1 이걸 명시
    @ManyToOne
    // 속성이름을 따로 지정할 수 있음
    @JoinColumn(name="fromUserId")
    private User fromUser;
    @ManyToOne
    @JoinColumn(name="toUserId")
    private User toUser;

    private LocalDateTime createDate;

    // Jpa를 통해서 save 했을 때만 작동, Native Query를 통해서는 작동하지 않음
    @PrePersist
    public void createDate() {
        this.createDate = LocalDateTime.now();
    }
}
