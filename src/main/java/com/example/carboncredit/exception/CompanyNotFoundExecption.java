package com.example.carboncredit.exception;

public class CompanyNotFoundExecption extends RuntimeException{
    public CompanyNotFoundExecption(){
        super("Out of request company need active");
    }
}
