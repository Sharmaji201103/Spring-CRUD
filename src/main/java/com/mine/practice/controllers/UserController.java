package com.mine.practice.controllers;

import com.mine.practice.dtos.ApiResponseDto;
import com.mine.practice.dtos.UserDetailsRequestDto;
import com.mine.practice.exceptions.UserAlreadyExistsException;
import com.mine.practice.exceptions.UserNotFoundException;
import com.mine.practice.exceptions.UserServiceLoginException;
import com.mine.practice.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    public UserService userService;

    @PostMapping("/new")
    public ResponseEntity<ApiResponseDto<?>> createUser(@Valid @RequestBody UserDetailsRequestDto userDetailsRequestDto) throws UserAlreadyExistsException, UserServiceLoginException {
        return userService.registerUser(userDetailsRequestDto);
    }

    @GetMapping("/get/all")
    public ResponseEntity<ApiResponseDto<?>> getAllUsers() throws UserServiceLoginException {
        return userService.getAllUsers();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponseDto<?>> updateUser(@Valid @RequestBody UserDetailsRequestDto userDetailsRequestDto,@PathVariable int id) throws UserServiceLoginException, UserNotFoundException {
        return userService.updateUser(userDetailsRequestDto,id);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponseDto<?>> deleteUser(@PathVariable int id) throws UserServiceLoginException, UserNotFoundException {
        return userService.deleteUser(id);
    }
}
