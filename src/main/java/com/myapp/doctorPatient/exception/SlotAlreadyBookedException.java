package com.myapp.doctorPatient.exception;

public class SlotAlreadyBookedException extends RuntimeException{

    public SlotAlreadyBookedException(String msg){
        super(msg);
    }
}
