package com.jspiders.taskapi.data.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class CreateUserRequest {
    @Length(min=3,max=45,message = " name should be grater-than 3")
    @NotBlank(message = "can not be null")
    private String name;


    @Email(message = "invalid Email")
    @NotBlank(message = "can not be null")
    private String email;


    @Length(min=10,max=10,message = "number always 10 digits")
    @NotBlank(message = "can not be null")
    private String mobile;


    @Length(min=6,max=15,message = "password should be min-6 char and max-15 char")
    @NotBlank(message = "can not be null")
    private String password;
}
