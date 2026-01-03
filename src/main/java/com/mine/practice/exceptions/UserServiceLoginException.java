package com.mine.practice.exceptions;

public class UserServiceLoginException extends Exception{
    public UserServiceLoginException(){
        super("Something went wrong, Please try again later.");
    }
}