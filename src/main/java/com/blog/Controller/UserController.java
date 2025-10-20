package com.blog.Controller;

import com.blog.Dto.UserDto;
import com.blog.Services.UserService;
import com.blog.playloads.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/add")
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto) {
           UserDto newUser = this.userService.createUser(userDto);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
    @PostMapping("update/{id}")
    public ResponseEntity<UserDto> updateUser(@RequestBody UserDto userDto,@PathVariable Integer id ) {
        UserDto user=this.userService.updateUser(userDto,id);
        return new ResponseEntity<>(user,HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Integer id) {
        UserDto userDto = this.userService.getUserById(id);
        return new ResponseEntity<>(userDto, HttpStatus.OK);
    }
    @GetMapping("all")
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<UserDto>
                userDtos = this.
                userService.
                getAllUsers();
        return new
                ResponseEntity<>
                (userDtos,
                        HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
   public ResponseEntity<ApiResponse> deleteUser(@PathVariable Integer id) {
        UserDto userDto = this.userService.deleteUser(id);
        return new ResponseEntity<ApiResponse>((new ApiResponse("user " +
                "deleted " +
                "successfully",
                true)), HttpStatus.OK);
   }
}
