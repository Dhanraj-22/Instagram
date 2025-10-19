package com.blog.Services;

import com.blog.Dto.UserDto;

import java.util.List;

public interface UserService {
     UserDto createUser(UserDto userDto);
     UserDto updateUser(UserDto userDto,Integer id);
     UserDto getUserById(Integer id);
     List<UserDto> getAllUsers();
     UserDto deleteUser(Integer id);

}
