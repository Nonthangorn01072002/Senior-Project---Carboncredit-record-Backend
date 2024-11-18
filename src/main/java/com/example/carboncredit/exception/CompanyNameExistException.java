package com.example.carboncredit.exception;

public class CompanyNameExistException extends RuntimeException {
    public CompanyNameExistException() {
        super("Company name is already exist");
    }
}
