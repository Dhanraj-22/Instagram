package com.blog.Services;

import com.blog.Dto.PostDto;
import com.blog.Entity.Post;

import java.util.List;

public interface PostService {
    PostDto create(PostDto postDto,Integer userId,Integer categoryId);
    Post update(PostDto postDto,Integer postId);
    void delete(PostDto postDto);
    Post findById(Integer postId);
    List<Post> findAll();
    List<Post> findAllByUserId(Integer userId);
    List<Post> findByCategoryId(Integer categoryId);
  List<Post> search(String title);

}
