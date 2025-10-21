package com.blog.Controller;

import com.blog.Configure.AppConstant;
import com.blog.Dto.PostDto;

import com.blog.Entity.Post;
import com.blog.Exception.ResourceNotFoundException;
import com.blog.Repositores.PostRepo;
import com.blog.Services.FileService;
import com.blog.Services
        .PostService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.beans.
        factory.annotation.Autowired;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.MultiValueMap;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;


@RestController
@RequestMapping("posts")
public class PostController {
    @Autowired
    private PostService postService;
    @Autowired
    private PostRepo postRepo;
    @Value("${project.image}")
    private String path;
    @Autowired
    private FileService fileService;
    @PostMapping("/user/{userId}/category/{categoryId}/posts")
    public ResponseEntity<PostDto> createPost(@RequestBody PostDto postDto
            ,@PathVariable Integer userId
            ,@PathVariable Integer categoryId) {
        PostDto pos=postService.create(postDto,userId,categoryId);
        return new ResponseEntity<PostDto>(pos, HttpStatus.CREATED);
    }

    @PostMapping("/post/update/{postId}")
     public ResponseEntity<PostDto> updatePost(@RequestBody PostDto postDto, @PathVariable Integer postId){
        PostDto update=postService.update(postDto,postId);
        return new ResponseEntity<PostDto>(update, HttpStatus.OK);
     }


    @PostMapping("/userId/{userId}")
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
    public ResponseEntity<List<PostDto>> findAll(@PathVariable @RequestParam(value = "pageNumber",defaultValue = AppConstant.PAGE_NUMBER,
                                                             required = false) Integer pageNumber,
                                               @PathVariable  @RequestParam(value = "pageSize",
                                                       defaultValue = AppConstant.PAGE_SIZE,required = false) Integer pageSize){
        List<PostDto> posts=postService.findAll(pageNumber,pageSize);
        return new ResponseEntity<List<PostDto>>(posts,HttpStatus.OK);
    }

    @GetMapping("/search/{keywords}")
    public ResponseEntity<List<PostDto>> searchPostByTitle(@PathVariable String keywords) {
        List<PostDto> result = this.postService.searchPost(keywords);
        return ResponseEntity.ok(result);
    }
    @PostMapping("image/upload/{postId}")
    public ResponseEntity<PostDto> uploadPostImage(
            @RequestParam("image")MultipartFile image,@PathVariable Integer postId
            ) throws IOException {
        PostDto post=postService.findById(postId);
       String fileName= this.fileService.uploadImage(path,image);

         post.setImageName(fileName);
       PostDto updated=  this.postService.update(post,postId);
        return new ResponseEntity<PostDto>(updated, HttpStatus.OK);
    }
    @GetMapping(value = "post/getImage/{imageName}",produces = MediaType.IMAGE_JPEG_VALUE)
    public void DownLoadImage(@PathVariable String imageName, HttpServletResponse response) throws IOException {
        InputStream resource=this.fileService.getResource(path,imageName);
        response.setContentType(MediaType.IMAGE_JPEG_VALUE);
        StreamUtils.copy(resource,response.getOutputStream());
    }


}
