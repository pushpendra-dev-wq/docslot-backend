package com.myapp.doctorPatient.exception;

public class TimeOverlapException extends RuntimeException{

    public TimeOverlapException(String msg){
        super(msg);
    }
}
