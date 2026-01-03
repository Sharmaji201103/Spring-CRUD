package com.mine.practice.services;

import com.mine.practice.dtos.ApiResponseDto;
import com.mine.practice.dtos.ApiResponseStatus;
import com.mine.practice.dtos.UserDetailsRequestDto;
import com.mine.practice.exceptions.UserAlreadyExistsException;
import com.mine.practice.exceptions.UserNotFoundException;
import com.mine.practice.exceptions.UserServiceLoginException;
import com.mine.practice.modals.User;
import com.mine.practice.repositories.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@Slf4j
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public ResponseEntity<ApiResponseDto<?>> registerUser(UserDetailsRequestDto newUserDetails) throws UserAlreadyExistsException, UserServiceLoginException {
        try{
            if(userRepository.findByUserName(newUserDetails.getUserName()) != null){
                throw new UserAlreadyExistsException("Registration failed: User already exists with username "+newUserDetails.getUserName());
            }
            if(userRepository.findByEmail(newUserDetails.getEmail()) != null){
                throw new UserAlreadyExistsException("Registration failed: User already exists with email "+newUserDetails.getEmail());
            }

            User user = new User();
            user.setUserName(newUserDetails.getUserName());
            user.setEmail(newUserDetails.getEmail());
            user.setPhone(newUserDetails.getPhone());
            user.setRegDateAndTime(LocalDateTime.now());

            userRepository.save(user);
            return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponseDto<>(ApiResponseStatus.SUCCESS.name(),"New user account has been created successfully"));
        }
        catch (UserAlreadyExistsException e){
            throw new UserAlreadyExistsException(e.getMessage());
        }
        catch (Exception e){
            log.error("Failed to create new user account: {}", e.getMessage());
            throw new UserServiceLoginException();
        }
    }

    @Override
    public ResponseEntity<ApiResponseDto<?>> getAllUsers() throws UserServiceLoginException {
        try{
            List<User> users = userRepository.findAllByOrderByRegDateAndTimeDesc();
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponseDto<>(ApiResponseStatus.SUCCESS.name(),users));
        }catch (Exception e){
            log.error("Failed to get all users from database: {}", e.getMessage());
            throw new UserServiceLoginException();
        }
    }

    @Override
    public ResponseEntity<ApiResponseDto<?>> updateUser(UserDetailsRequestDto newUserDetails,int id) throws UserNotFoundException, UserServiceLoginException {
        try{
            User user=userRepository.findById(id).orElseThrow(()->new UserNotFoundException("User not found with id "+id));
            user.setEmail(newUserDetails.getEmail());
            user.setUserName(newUserDetails.getUserName());
            user.setPhone(newUserDetails.getPhone());

            userRepository.save(user);
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponseDto<>(ApiResponseStatus.SUCCESS.name(),"User has been updated successfully"));
        }
        catch (UserNotFoundException e){
            throw new UserNotFoundException(e.getMessage());
        }
        catch (Exception e){
            log.error("Failed to update user account: {}", e.getMessage());
            throw new UserServiceLoginException();
        }
    }

    @Override
    public ResponseEntity<ApiResponseDto<?>> deleteUser(int id) throws UserNotFoundException, UserServiceLoginException {
        try{
            User user=userRepository.findById(id).orElseThrow(()->new UserNotFoundException("User not found with id "+id));
            userRepository.delete(user);

            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponseDto<>(ApiResponseStatus.SUCCESS.name(), "User has been deleted successfully"));
        }catch (UserNotFoundException e){
            throw new UserNotFoundException(e.getMessage());
        }
        catch (Exception e){
            log.error("Failed to delete user account: {}", e.getMessage());
            throw new UserServiceLoginException();
        }
    }
}
