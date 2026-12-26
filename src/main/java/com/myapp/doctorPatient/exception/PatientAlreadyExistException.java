package com.myapp.doctorPatient.exception;

public class PatientAlreadyExistException extends RuntimeException {

    public PatientAlreadyExistException(String msg){
        super(msg);

    }
}
