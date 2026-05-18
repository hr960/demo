package com.example.demo.service;

import com.example.demo.entity.Comment;
import com.example.demo.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;

    public List<Comment> getCommentsByPoiId(Long poiId, String sortBy) {
        if ("latest".equals(sortBy)) {
            return commentRepository.findByPoiIdOrderByCreateTimeDesc(poiId);
        }
        return commentRepository.findByPoiIdOrderByLikeCountDesc(poiId);
    }

    public Comment postComment(Comment comment) {
        comment.setLikeCount(0);
        comment.setIsLiked(false);
        comment.setCreateTime(java.time.LocalDate.now().toString());
        return commentRepository.save(comment);
    }

    public Comment toggleLike(Long commentId) {
        Comment comment = commentRepository.findById(commentId).orElse(null);
        if (comment == null) return null;
        boolean wasLiked = Boolean.TRUE.equals(comment.getIsLiked());
        comment.setIsLiked(!wasLiked);
        comment.setLikeCount(wasLiked ? comment.getLikeCount() - 1 : comment.getLikeCount() + 1);
        return commentRepository.save(comment);
    }
}
