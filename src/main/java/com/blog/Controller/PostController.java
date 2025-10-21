package com.blog.Controller;

import com.blog.Dto.PostDto;

import com.blog.Entity.Post;
import com.blog.Services
        .PostService;

import lombok.AllArgsConstructor;
import org.springframework.beans.
        factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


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


    @GetMapping("/userId/{userId}")
    public ResponseEntity<List<PostDto>> getPostByUserId(@PathVariable Integer userId) {
        List<PostDto> posts=postService.findAllByUserId(userId);
        return new ResponseEntity<List<PostDto>>(posts,HttpStatus.OK);
    }


    @GetMapping("/categoryId/{categoryId}")
    public ResponseEntity<List<PostDto>> getPostByCategoryId(@PathVariable
                                                                 Integer categoryId) {
        List<PostDto> posts=postService.findByCategoryId(categoryId);
        return new ResponseEntity<List<PostDto>>(posts,HttpStatus.OK);
    }

    @GetMapping("/getAllPost")
    public ResponseEntity<List<PostDto>> findAll() {
        List<PostDto> posts=postService.findAll();
        return new ResponseEntity<List<PostDto>>(posts,HttpStatus.OK);
    }

}
