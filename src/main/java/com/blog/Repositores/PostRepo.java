package com.blog.Repositores;

import com.blog.Entity.Category;
import com.blog.Entity.Post;
import com.blog.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepo extends JpaRepository<Post, Integer> {
    List<Post> findByCategory(Category category);
    List<Post> findByUser(User user);

}
