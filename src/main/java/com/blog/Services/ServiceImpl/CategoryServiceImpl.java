package com.blog.Services.ServiceImpl;

import com.blog.Dto.CategoryDto;
import com.blog.Entity.Category;
import com.blog.Exception.ResourceNotFoundException;
import com.blog.Repositores.CategoryRepo;
import com.blog.Services.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService
{
    @Autowired
    private CategoryRepo categoryRepo;

    @Autowired
    private ModelMapper modelMapper;
    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        Category cat=modelMapper.map(categoryDto, Category.class);
        cat=categoryRepo.save(cat);
        return modelMapper.map(cat,CategoryDto.class);
    }

    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto,Integer id) {
           Category cat=categoryRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Category","id",id));
           cat.setCategoryTitle(categoryDto.getCategoryTitle());
           cat.setCategoryDescription(categoryDto.getCategoryDescription());
           cat=categoryRepo.save(cat);
        return modelMapper.map(cat,CategoryDto.class);
    }

    @Override
    public void deleteCategory(Integer id) {
           Category cat=categoryRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Category","id",id));
           categoryRepo.delete(cat);
    }

    @Override
    public CategoryDto getCategory(Integer categoryId) {
        Category cat=categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category","id",categoryId));

        return modelMapper.map(cat,CategoryDto.class);
    }

    @Override
    public List<CategoryDto> getAllCategories() {
        List<Category> cats=categoryRepo.findAll();

        return cats.stream().map((cat)->this.modelMapper.map(cat,CategoryDto.class)).collect(Collectors.toList());
    }
}
