package com.myapp.doctorPatient.exception;

public class InvalidCredentialException extends RuntimeException{

    public InvalidCredentialException(String str){
        super(str);
    }

}
