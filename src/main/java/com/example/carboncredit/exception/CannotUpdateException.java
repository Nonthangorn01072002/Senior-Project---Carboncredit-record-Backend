package com.example.carboncredit.exception;

public class CannotUpdateException extends RuntimeException{
    public CannotUpdateException(){
        super("Cannot update status.");
    }
}
