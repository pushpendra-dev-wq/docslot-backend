package com.myapp.doctorPatient.exception;

public class SlotNotFoundException extends RuntimeException{

    public SlotNotFoundException(String msg){
        super(msg);
    }

}
