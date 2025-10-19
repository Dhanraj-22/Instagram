package com.blog.Services.ServiceImpl;

import com.blog.Dto.UserDto;
import com.blog.Entity.User;
import com.blog.Exception.ResourceNotFoundException;
import com.blog.Repositores.UserRepo;
import com.blog.Services.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserRepo userRepo;

    @Autowired
    private ModelMapper modelMapper;


    @Override
    public UserDto createUser(UserDto userDto) {
      User user =modelMapper.map(userDto,User.class);
      User savedUser=userRepo.save(user);
      return modelMapper.map(savedUser,UserDto.class);
    }



    @Override
    public UserDto updateUser(UserDto userDto, Integer id) {
        User user=userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("User","id",id));
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setAbout(userDto.getAbout());
        User savedUser=userRepo.save(user);

        return modelMapper.map(savedUser,UserDto.class);
    }

    @Override
    public UserDto getUserById(Integer id) {
        UserDto userDto=modelMapper.map(userRepo.findById(id),UserDto.class);
        User savedUser;
        savedUser = userRepo.findById(id).orElseThrow(()->new  ResourceNotFoundException("User","id",id));
        return modelMapper.map(savedUser,UserDto.class);
    }

    @Override
    public List<UserDto> getAllUsers() {
            List<User> users=userRepo.findAll();

        return users.stream().map(user -> modelMapper.map(user,UserDto.class)).collect(Collectors.toList());
    }

    @Override
    public UserDto deleteUser(Integer id) {
        User user=userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("User","id",id));
        userRepo.delete(user);
        return modelMapper.map(user,UserDto.class);
    }
}
