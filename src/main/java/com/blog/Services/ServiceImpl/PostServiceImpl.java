package com.blog.Services.ServiceImpl;

import com.blog.Dto.PostDto;
import com.blog.Entity.Category;
import com.blog.Entity.Post;
import com.blog.Entity.User;
import com.blog.Exception.ResourceNotFoundException;
import com.blog.Repositores.CategoryRepo;
import com.blog.Repositores.PostRepo;
import com.blog.Repositores.UserRepo;
import com.blog.Services.PostService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
@Service
public class PostServiceImpl implements PostService {
    @Autowired
    private PostRepo postRepo;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private CategoryRepo categoryRepo;
    @Override
    public PostDto create(PostDto postDto,Integer userId,Integer categoryId) {

        User user=userRepo.findById(userId).orElseThrow(()->
                new ResourceNotFoundException("user","user id",userId));

        Category category=categoryRepo.findById(categoryId).orElseThrow(()->
                new ResourceNotFoundException("category","category id",categoryId));

      Post post=  this.modelMapper.map(postDto, Post.class);
      post.setImageName("default.png");
      post.setAddedDate(new Date());
      post.setCategory(category);
      post.setUser(user);
      Post postsave= postRepo.save(post);
        return modelMapper.map(postsave,PostDto.class);
    }

    @Override
    public Post update(PostDto postDto, Integer postId) {
        return null;
    }

    @Override
    public void delete(PostDto postDto) {

    }

    @Override
    public Post findById(Integer postId) {
        return null;
    }

    @Override
    public List<Post> findAll() {
        return List.of();
    }

    @Override
    public List<Post> findAllByUserId(Integer userId) {
        return List.of();
    }

    @Override
    public List<Post> findByCategoryId(Integer categoryId) {
        return List.of();
    }

    @Override
    public List<Post> search(String title) {
        return List.of();
    }
}
