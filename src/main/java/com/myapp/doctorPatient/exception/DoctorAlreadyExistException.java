package com.myapp.doctorPatient.exception;

public class DoctorAlreadyExistException extends RuntimeException{

    public DoctorAlreadyExistException(String msg){
        super(msg);
    }
}
