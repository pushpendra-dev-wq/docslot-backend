package com.myapp.doctorPatient.exception;

public class UserAlreadyExistException extends RuntimeException{

    public UserAlreadyExistException(String str){
        super(str);
    }
}
