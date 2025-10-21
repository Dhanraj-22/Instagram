package com.blog.Services;

import com.blog.Dto.PostDto;
import com.blog.Entity.Post;

import java.util.List;

public interface PostService {
    PostDto create(PostDto postDto,Integer userId,Integer categoryId);
    Post update(PostDto postDto,Integer postId);
    void delete(Integer postId);



    PostDto findById(Integer postId);
    List<PostDto> findAll();
    List<PostDto> findAllByUserId(Integer userId);
    List<PostDto> findByCategoryId(Integer categoryId);
  List<Post> search(String title);

}
