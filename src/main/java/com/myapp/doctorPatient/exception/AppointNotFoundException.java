package com.myapp.doctorPatient.exception;

public class AppointNotFoundException extends RuntimeException{
    public AppointNotFoundException(String msg){
        super(msg);
    }
}
