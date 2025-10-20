package com.blog.Controller;

import com.blog.Dto.PostDto;
import com.blog.Entity.Post;
import com.blog.Services.PostService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("posts")
public class PostController {
    @Autowired
    private PostService postService;

    @PostMapping("/user/{userId}/category/{categoryId}/posts")
    public ResponseEntity<PostDto> createPost(@RequestBody PostDto postDto
            ,@PathVariable Integer userId
            ,@PathVariable Integer categoryId) {
        PostDto pos=postService.create(postDto,userId,categoryId);
        return new ResponseEntity<PostDto>(pos, HttpStatus.CREATED);
    }
}
