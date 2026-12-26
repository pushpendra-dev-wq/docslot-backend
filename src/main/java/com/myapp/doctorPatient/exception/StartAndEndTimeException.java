package com.myapp.doctorPatient.exception;

public class StartAndEndTimeException extends RuntimeException{

    public StartAndEndTimeException(String str){
        super(str);
    }
}
