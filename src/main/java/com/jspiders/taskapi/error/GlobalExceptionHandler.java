package com.jspiders.taskapi.error;

import com.jspiders.taskapi.error.task.InvalidDescriptionException;
import com.jspiders.taskapi.error.task.InvalidTitleException;
import com.jspiders.taskapi.error.user.InvalidEmailException;
import com.jspiders.taskapi.error.user.InvalidMobileException;
import com.jspiders.taskapi.error.user.InvalidNameException;
import com.jspiders.taskapi.error.user.InvalidPasswordException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(InvalidNameException.class)
    public ResponseEntity<String> handleInvalidNameException(InvalidNameException e) {
        System.out.println("handleInvalidNameException");
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
    @ExceptionHandler(InvalidPasswordException.class)
    public ResponseEntity<String> handleInvalidPasswordException(InvalidPasswordException e) {
        System.out.println("handleInvalidPasswordException");
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
    @ExceptionHandler(InvalidEmailException.class)
    public ResponseEntity<String> handleInvalidEmailException(InvalidEmailException e) {
        System.out.println("handleInvalidEmailException");
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
    @ExceptionHandler(InvalidMobileException.class)
public  ResponseEntity<String> handleInvalidMobileException(InvalidMobileException e) {
        System.out.println("handleInvalidMobileException");
        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
    @ExceptionHandler(InvalidTitleException.class)
    public ResponseEntity<String> handleinvalidTitleException(InvalidTitleException e){
        log.info("handleInvalidTitleException");
        return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
    @ExceptionHandler(InvalidDescriptionException.class)
    public ResponseEntity<String> handleInvalidDescriptionException(InvalidDescriptionException e){
        log.info("handleInvalidDescriptionException");
        return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
@ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity <Map<String,String>>methodArgumentNotValidExceptionHandler(MethodArgumentNotValidException e) {
        System.out.println("methodArgumentNotValidExceptionHandler");
    Map<String,String> errmap=new HashMap<>();
//        FieldError fieldError=e.getFieldError();
//        String filed=fieldError.getField();
//        String message=fieldError.getDefaultMessage();
//        Map<String,String> errmap=new HashMap<>();
//        errmap.put(filed,message);
    List<FieldError> fieldErrors=e.getFieldErrors();
    for(FieldError fieldError:fieldErrors){
        String field=fieldError.getField();
        String errorMessage=fieldError.getDefaultMessage();
        errmap.put(field,errorMessage);
    }


log.error("Error inside Validation Exception :{}",errmap);
        return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errmap);
}
}
