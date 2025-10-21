package com.blog.Repositores;

import com.blog.Entity.Category;
import com.blog.Entity.Post;
import com.blog.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PostRepo extends JpaRepository<Post, Integer> {
    List<Post> findByCategory(Category category);
    List<Post> findByUser(User user);
    @Query("select p from Post p where p.title like :key")
    List<Post> findByTitleContaining(@Param("key") String title);

}
