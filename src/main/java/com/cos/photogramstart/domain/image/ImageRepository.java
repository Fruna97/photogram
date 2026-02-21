package com.cos.photogramstart.domain.image;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ImageRepository extends JpaRepository<Image, Integer>{
    
    @Query(value = "SELECT * FROM image WHERE userId IN (SELECT toUserId FROM subscribe  WHERE fromUserId = :principalId)", nativeQuery = true)
    // Pageable을 넣어놓기만 하면 내부적으로 알아서 컨트롤러에 설정한 대로 가져옴 (내림차순 3건)
    // 쿼리문 마지막에 ORDER BY id DESC LIMIT 3 을 한 것과 같음
    // 리턴 타입을 List에서 Page로 바꿔주면 url에 쿼리스트링으로 명시하면 그 페이지만 가져옴 ex. ?page=0 : 첫번째 페이지(이미지 3개) 가져옴
    Page<Image> mStory(int principalId, Pageable pageable);

    @Query(value = "SELECT i.* FROM image i INNER JOIN (SELECT l.imageId, COUNT(*) likeCount FROM likes l GROUP BY l.imageId) c ON i.id = c.imageId ORDER BY c.likeCount DESC", nativeQuery = true)
    List<Image> mPopular();
}
