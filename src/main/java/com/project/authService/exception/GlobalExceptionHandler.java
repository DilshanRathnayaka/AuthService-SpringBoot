package com.project.authService.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(value={RoleException.class})
    public ResponseEntity<String> roleExceptionHandler(RoleException roleException) {
        return new ResponseEntity<>(roleException.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(value={PrivilegeException.class})
    public ResponseEntity<String> privilegeExceptionHandler(PrivilegeException privilegeException) {
        return new ResponseEntity<>(privilegeException.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(value={UserException.class})
    public ResponseEntity<String> userExceptionHandler(UserException userException) {
        return new ResponseEntity<>(userException.getMessage(), HttpStatus.BAD_REQUEST);
    }
}
