package com.jspiders.taskapi.services.impl;

import com.jspiders.taskapi.data.user.*;
import com.jspiders.taskapi.error.user.InvalidEmailException;
import com.jspiders.taskapi.error.user.InvalidMobileException;
import com.jspiders.taskapi.error.user.InvalidNameException;
import com.jspiders.taskapi.error.user.InvalidPasswordException;
import com.jspiders.taskapi.services.AppUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestHeader;
import tools.jackson.databind.ObjectMapper;

import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class AppUserServiceImpl implements AppUserService {
    private final ObjectMapper mapper;
    private final AppuserRepository appuserRepository;
    private static Map<Long,AppUser>userDb = new HashMap<>();

    @Override
    public ResponseEntity<CreateUserResponse> createUser(CreateUserRequest createUserRequest) {
        log.info("Inside createUserRequest createUser() ✅ ");

        //logics




 //Setting data

//        System.out.println(createUserRequest.getEmail());
//        System.out.println(createUserRequest.getPassword());
//        System.out.println(createUserRequest.getMobile());
//        System.out.println(createUserRequest.getName());

//        Validating


//validateEmail(createUserRequest);
//validatePassword(createUserRequest);
//validateMobile(createUserRequest);
//validateName(createUserRequest);





// saving in database

        AppUser appuser= mapper.convertValue(createUserRequest,AppUser.class);
        appuser.setActive(true);


        AppUser appuser1 =appuserRepository.save(appuser);
        Long userId=appuser1.getUserId();


        CreateUserResponse response = new CreateUserResponse();
        response.setMessage("User Created");
        response.setUserID(userId);
//        Long userID=saveUSer(createUserRequest);





        log.info("UserCreated inside database UserCreated");




        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Override
    public ResponseEntity<String> updateUser() {
      log.info("Inside updateUser updateUser() ✅ ");



        //logics
        return ResponseEntity.status(HttpStatus.CREATED).body("User updated successfully");
    }

    @Override
    public ResponseEntity<String> deleteUser( String email, String mobile, String password) {
        log.info("Inside DeleteUsers deleteUser ✅ ");

        //logics

        return ResponseEntity.status(HttpStatus.CREATED).body("User deleted successfully");
    }

    @Override
    public ResponseEntity<List<AppUserDTO>> getAllUsers(Long userId){


        boolean isPresent = appuserRepository.existsById(userId);
        if(isPresent==false)
        {
            throw new IllegalArgumentException("Security ERROR : USERID is not VALID");
        }



        List<AppUser> appUserList = appuserRepository.findAll();
        List<AppUserDTO> appUserDTOS=new ArrayList<>();





        for(AppUser appUser1:appUserList){

            AppUserDTO appuserdto=mapper.convertValue(appUser1,AppUserDTO.class);
            appUserDTOS.add(appuserdto);
        }




//return response
    return ResponseEntity.status(HttpStatus.OK).body(appUserDTOS);
    }

    @Override
    public ResponseEntity<AppUserDTO> getUserById(Long UserId) {
        //execute bussiness logic

        //perform db operation
        AppUser appUser = userDb.get(UserId);

        AppUserDTO response=mapper.convertValue(appUser,AppUserDTO.class);
        //return response object
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Override
    public ResponseEntity<AppUserDTO> getUserByEmail(String email) {
        return null;
    }


    @Override
    public ResponseEntity<LoginResponse> login(LoginRequest loginRequest) {
log.info(" inside Login()");
String userId;
LoginResponse loginResponse;
boolean isPresent =appuserRepository.existsByEmailAndPassword(loginRequest.getEmail(),loginRequest.getPassword());
if(isPresent==true){

    Optional<AppUser> userOptional=appuserRepository.findByEmail(loginRequest.getEmail());
    AppUser appUser=userOptional.get();
    loginResponse=mapper.convertValue(appUser,LoginResponse.class);
    loginResponse.setMessage("User Logged in successfully");
//    userId=String.valueOf(userOptional.get().getUserId());


}
else

{
    throw new IllegalArgumentException("Invalid email or password");
}
        return ResponseEntity.ok(loginResponse);
    }
    @Override
    public ResponseEntity<String> updateUserEmail(Long userId, UpdateUserEmailRequest updateUserEmailRequest) {
      boolean isPresnt =appuserRepository.existsById(userId);
      if(isPresnt==false){
          throw new IllegalArgumentException("Security ERROR : USERID is not VALID");
      }
      Optional<AppUser> appUserOptional=appuserRepository.findByEmailAndUserId(updateUserEmailRequest.getOldEmail(),
              updateUserEmailRequest.getUserId());

      if(appUserOptional.isEmpty()){
          throw new IllegalArgumentException("Invalid email or password");
      }
      else
      {
          AppUser appuser=appUserOptional.get();
          appuser.setEmail(updateUserEmailRequest.getNewEmail());
          appuserRepository.save(appuser);
      }

        return ResponseEntity.ok("User Email Updated successfully");
    }

    @Override
    public ResponseEntity<String> updateUSerName(Long userId, UpdateUserNameRequest updateUserNameRequest) {
        boolean isData = appuserRepository.existsById(userId);

        if (isData == false) {
            throw new IllegalArgumentException("Security ERROR : USERID is not VALID");
        }

        Optional<AppUser> appuserOptional = appuserRepository.findByNameAndUserId(updateUserNameRequest.getOldName(), updateUserNameRequest.getUserId());
        if (appuserOptional.isEmpty()) {
            throw new IllegalArgumentException("Invalid Name or ID");
        } else {
            AppUser appuser = appuserOptional.get();
            appuser.setName(updateUserNameRequest.getNewName());
            appuserRepository.save(appuser);
        }
        return ResponseEntity.status(HttpStatus.OK).body("User Updated USerName  successfully");
    }

    @Override
    public ResponseEntity<String> updateUserPhone(Long userId, UpdateUserPhoneRequest updateUserPhoneRequest) {
        boolean isNumber = appuserRepository.existsById(userId);
        if (isNumber == false) {
            throw new IllegalArgumentException("Security ERROR : USERID is not VALID");
        }
        Optional<AppUser> appUserOptioanl = appuserRepository.findByMobileAndUserId(updateUserPhoneRequest.getOldPhone(), updateUserPhoneRequest.getUserId());
        AppUser appuser;
        if (appUserOptioanl.isEmpty()) {
            throw new IllegalArgumentException("Invalid phoneNumber  or ID");
        } else {
            appuser = appUserOptioanl.get();
            appuser.setMobile(updateUserPhoneRequest.getNewPhone());
            appuserRepository.save(appuser);
        }
        return ResponseEntity.status(HttpStatus.OK).body("User Phone Updated successfully");
    }

    // update monile number assingment....
    public void validateName(CreateUserRequest createUserRequest) {
        if(createUserRequest.getName()!=null &&createUserRequest.getName().length()<3){
            InvalidNameException invalidNameException = new InvalidNameException("Name Should be 4 characters");
            throw invalidNameException;
        }
}
public void validateEmail(CreateUserRequest createUserRequest) {
        if(createUserRequest.getEmail()!=null && createUserRequest.getEmail().length()<8){
            InvalidEmailException invalidEmailException=new InvalidEmailException("Eamil Should be Greaterthan 8 characters ");
            throw invalidEmailException;
    }
}
public void validatePassword(CreateUserRequest createUserRequest) {
        if(createUserRequest.getPassword()!=null && createUserRequest.getPassword().length()<5){
            InvalidPasswordException invalidPasswordException=new InvalidPasswordException("Password should be 6 characters");
            throw invalidPasswordException;
        }
}
public void validateMobile(CreateUserRequest createUserRequest) {
        if(createUserRequest.getMobile()!=null && createUserRequest.getMobile().length()<10){
            InvalidMobileException invalidMobileException=new InvalidMobileException("Mobile should be 10 dig");
            throw invalidMobileException;
        }
}

private Long saveUSer(CreateUserRequest createUserRequest) {
        AppUser appUser=new AppUser();
        appUser.setName(createUserRequest.getName());
        appUser.setMobile(createUserRequest.getMobile());
        appUser.setPassword(createUserRequest.getPassword());
        appUser.setEmail(createUserRequest.getEmail());
    Random random=new Random();
    Long userId=random.nextLong();
    appUser.setUserId(userId);
    appUser.setActive(true);
    userDb.put(userId,appUser);
    return userId;
}


}

