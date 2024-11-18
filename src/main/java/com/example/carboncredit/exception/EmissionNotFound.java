package com.example.carboncredit.exception;

public class EmissionNotFound extends RuntimeException{
    public EmissionNotFound() {
        super("Emission not found");
    }
}
