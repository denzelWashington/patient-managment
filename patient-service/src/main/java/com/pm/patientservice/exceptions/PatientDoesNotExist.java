package com.pm.patientservice.exceptions;

public class PatientDoesNotExist extends RuntimeException {
    public PatientDoesNotExist(String message) {
        super(message);
    }

}
