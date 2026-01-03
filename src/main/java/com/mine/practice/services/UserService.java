package com.mine.practice.services;

import com.mine.practice.dtos.ApiResponseDto;
import com.mine.practice.dtos.UserDetailsRequestDto;
import com.mine.practice.exceptions.UserAlreadyExistsException;
import com.mine.practice.exceptions.UserNotFoundException;
import com.mine.practice.exceptions.UserServiceLoginException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface UserService {

    ResponseEntity<ApiResponseDto<?>> registerUser(UserDetailsRequestDto newUser)
            throws UserAlreadyExistsException, UserServiceLoginException;

    ResponseEntity<ApiResponseDto<?>> getAllUsers()
            throws UserServiceLoginException;

    ResponseEntity<ApiResponseDto<?>> updateUser(UserDetailsRequestDto newUser,int id)
            throws UserNotFoundException,UserServiceLoginException;

    ResponseEntity<ApiResponseDto<?>> deleteUser(int id)
            throws UserNotFoundException,UserServiceLoginException;
}
