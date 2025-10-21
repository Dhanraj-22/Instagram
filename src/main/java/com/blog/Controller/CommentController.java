package com.blog.Controller;

import com.blog.Dto.CommentDto;
import com.blog.Services.CommentService;
import com.blog.playloads.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comment")
public class CommentController {
    @Autowired
    private CommentService commentService;

    @PostMapping("/post/{postId}")
    public ResponseEntity<CommentDto> createComment(@RequestBody CommentDto comment, @PathVariable Integer postId) {
        CommentDto commentDto=this.commentService.createComment(comment,postId);
        return new  ResponseEntity<CommentDto>(commentDto, HttpStatus.CREATED);
    }
    @DeleteMapping("/comment/{id}")
    public ResponseEntity<ApiResponse> deleteComment(@PathVariable Integer id)
    {
        this.commentService.deleteComment(id);
        return new ResponseEntity<ApiResponse>((new ApiResponse("comment delete successfull",false)), HttpStatus.OK);
    }
}
