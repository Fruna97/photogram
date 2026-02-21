package com.cos.photogramstart.service;

import org.springframework.stereotype.Service;

import com.cos.photogramstart.domain.comment.Comment;
import com.cos.photogramstart.domain.comment.CommentRepository;
import com.cos.photogramstart.domain.image.Image;
import com.cos.photogramstart.domain.user.User;
import com.cos.photogramstart.domain.user.UserRepository;
import com.cos.photogramstart.handler.ex.CustomApiException;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class CommentService {
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;

    @Transactional
    public Comment 댓글쓰기(String content, int imageId, int userId) {


        // Image 객체는 쓸모없고, NativeQuery는 안먹어서 .save()를 사용하기만을 위한 객체를 만들어야 할 때
        // Tip : 객체를 만들 때 id값만 담아서 insert 할 수 있다(어차피 삽입 할 때 다른정보는 필요없음)
        // 대신 return 시에 image 객체는 id값만 가지고 있는 빈 객체를 리턴받음
        Image image = new Image();
        image.setId(imageId);

        // User는 username이 필요해서 들고와야함
        User userEntity = userRepository.findById(userId).orElseThrow(() -> {
            throw new CustomApiException("유저 아이디를 찾을 수 없습니다.");
        });

        Comment comment = new Comment();
        comment.setContent(content);
        comment.setImage(image);
        comment.setUser(userEntity);

        return commentRepository.save(comment);
        //return commentRepository.mSave(content, imageId, userId);
    }

    @Transactional
    public Comment 댓글삭제(int id) {
        try {
            commentRepository.deleteById(id);
        } catch (Exception e) {
            throw new CustomApiException(e.getMessage());
        }
        return null;
    }
}
