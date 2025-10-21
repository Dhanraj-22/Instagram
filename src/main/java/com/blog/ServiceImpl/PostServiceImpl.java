package com.blog.ServiceImpl;

import com.blog.Dto.PostDto;
import com.blog.Entity.Category;
import com.blog.Entity.Post;
import com.blog.Entity.User;
import com.blog.Exception.ResourceNotFoundException;
import com.blog.Repositores.CategoryRepo;
import com.blog.Repositores.PostRepo;
import com.blog.Repositores.UserRepo;
import com.blog.Services.PostService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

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
    public PostDto update(PostDto postDto, Integer postId) {
        Post post=postRepo.findById(postId).orElseThrow(()->
                new ResourceNotFoundException("post","post id",postId));
        post.setTitle(postDto.getTitle());
        post.setContent(postDto.getContent());
        post=postRepo.save(post);

          return modelMapper.map(post,PostDto.class);
    }

    @Override
    public void delete(Integer postId) {
   Post post=postRepo.findById(postId).orElseThrow(()->
            new ResourceNotFoundException("post","post id",postId));
   postRepo.delete(post);
    }

    @Override
    public PostDto findById(Integer postId) {
        Post post=postRepo.findById(postId)
                .orElseThrow(()->
                new ResourceNotFoundException
                        ("post","post id",postId));
        return modelMapper.map(post,PostDto.class);
    }

    @Override
    public List<PostDto> findAll(Integer  pageNumber, Integer pageSize) {
         pageSize=5;
        pageNumber=1;
        Pageable p = PageRequest.of(pageNumber,pageSize);
        Page<Post> posts=postRepo.findAll(p);

        return posts.stream().map(post->
                modelMapper.map(post,PostDto.class)).
                collect(Collectors.toList());
    }

    @Override
    public List<PostDto> findAllByUserId(Integer userId) {
        User user=userRepo.findById(userId).orElseThrow(()->
                new ResourceNotFoundException("user"
                        ,"user id",userId));
        List<Post> posts=postRepo.findByUser(user);
        return posts.stream().map(post->
                modelMapper.map(post,PostDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<PostDto> findByCategoryId(Integer categoryId) {
        Category category=categoryRepo.findById(categoryId).orElseThrow(()->new
                ResourceNotFoundException("category","category id",categoryId));
        List<Post> posts=postRepo.findByCategory(category);

        return posts.stream().map((post)->modelMapper
                .map(post,PostDto.class)).collect(Collectors.toList());
    }

    @Override
    public List<PostDto> searchPost(String keywords) {
        List<Post> posts=  this.postRepo.findByTitleContaining(keywords);
        List<PostDto> postDto=   posts.stream().map((post)->this.modelMapper.map(posts, PostDto.class)).collect(Collectors.toList());
        return postDto;
    }
}
