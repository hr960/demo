package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Comment;
import com.example.demo.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/comment")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/list")
    public Result<List<Comment>> getCommentList(
            @RequestParam Long poiId,
            @RequestParam(defaultValue = "hot") String sortBy) {
        return Result.success(commentService.getCommentsByPoiId(poiId, sortBy));
    }

    @PostMapping("/add")
    public Result<Comment> postComment(@RequestBody Comment comment) {
        return Result.success(commentService.postComment(comment));
    }

    @PostMapping("/like/{id}")
    public Result<Comment> toggleLike(@PathVariable Long id) {
        Comment comment = commentService.toggleLike(id);
        if (comment == null) return Result.error(404, "评论不存在");
        return Result.success(comment);
    }
}
