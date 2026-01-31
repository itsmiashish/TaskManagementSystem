package com.jspiders.taskapi.controllers;

import com.jspiders.taskapi.data.user.*;
import com.jspiders.taskapi.services.AppUserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final Logger logger= LoggerFactory.getLogger(UserController.class);

    private  final AppUserService appUserService;
    @Autowired
    public UserController(AppUserService appUserService) {
        this.appUserService = appUserService;
    }

     @PostMapping
    public ResponseEntity<CreateUserResponse> createUser(@RequestBody @Valid CreateUserRequest createUserRequest) {
        logger.info("createUser {}",createUserRequest);

        ResponseEntity<CreateUserResponse> response = appUserService.createUser(createUserRequest);
        return response;
    }
   @PatchMapping("/email")
   ResponseEntity<String> updateUser(@RequestHeader Long userId, @RequestBody UpdateUserEmailRequest updateUserEmailRequest)
   {
       logger.info("updateUser");

       ResponseEntity<String> response = appUserService.updateUserEmail(userId, updateUserEmailRequest);
       return response;
   }
   @PatchMapping("/name")
   ResponseEntity<String> updateUSerName(@RequestHeader Long userId, @RequestBody UpdateUserNameRequest updateUserNameRequest)
   {
       logger.info("updateUSerName");
       ResponseEntity<String> response =appUserService.updateUSerName(userId,updateUserNameRequest);
       return response;
   }
    @PatchMapping("/number")
    ResponseEntity<String> updateUSerphone(@RequestHeader Long userId, @RequestBody UpdateUserPhoneRequest updateUserPhoneRequest)
    {
        logger.info("updateUserPhone");
        ResponseEntity<String> response =appUserService.updateUserPhone(userId,updateUserPhoneRequest);
        return response;
    }

   @DeleteMapping
   ResponseEntity<String> deleteUser(String email,String mobile,String password)
   {
       logger.info("deleteUser");


       ResponseEntity<String> response = appUserService.deleteUser(email,mobile,password);
       return response;
   }
@GetMapping
ResponseEntity<List<AppUserDTO>>getAllUsers(@RequestHeader Long userId)
{
    logger.info("getAllUsers");


    ResponseEntity<List<AppUserDTO>> response = appUserService.getAllUsers(userId);
    return response;
}
@GetMapping("/{userId}")
ResponseEntity<AppUserDTO> getUserById(@PathVariable Long userId)
{
    logger.info("getUserByID");

    ResponseEntity<AppUserDTO> response = appUserService.getUserById(userId);
    return response;
}
@PostMapping("/login")
    ResponseEntity<LoginResponse>login(@RequestBody  LoginRequest loginRequest)
{
    logger.info("login");
    ResponseEntity<LoginResponse> response = appUserService.login(loginRequest);
    return response;
}
}
