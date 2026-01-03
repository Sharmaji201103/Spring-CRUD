package com.mine.practice.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDetailsRequestDto {

    @NotBlank(message = "Username is required")
    @Size(max=20,message="Username can have atmost 20 character!")
    @Size(min=3,message="Username must have atleast 3 character!")
    private String userName;


    @Email(message="Email is not in valid format")
    @NotBlank(message = "Email is required")
    private String email;


    @NotBlank(message = "Phone number is required!")
    @Size(min=10,max=10,message = "Phone no must have 10 characters!")
    @Pattern(regexp = "^[0-9]*$", message = "Phone no must contain only digits")
    private String phone;

}
