package com.blog.Dto;

import com.blog.Entity.Comment;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PostDto {
    private Integer id;
    private String title;
    private String content;
    private String imageName;
    private String addedDate;
    private UserDto user;
    private CategoryDto category;
    private Set<Comment> comments=new HashSet<>();
}
