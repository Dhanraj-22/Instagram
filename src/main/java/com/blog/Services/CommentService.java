package com.blog.Services;

import com.blog.Dto.CommentDto;

public interface CommentService {
    public CommentDto createComment(CommentDto comment,Integer postId);
    void deleteComment(Integer commentId);
}
