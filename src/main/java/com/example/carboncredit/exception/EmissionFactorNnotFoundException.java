package com.example.carboncredit.exception;

public class EmissionFactorNnotFoundException extends RuntimeException{
    public EmissionFactorNnotFoundException(){
        super("Emission Factor Not Found");
    }
}
