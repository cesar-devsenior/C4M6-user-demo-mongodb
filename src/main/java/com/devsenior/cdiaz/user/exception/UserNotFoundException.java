package com.devsenior.cdiaz.user.exception;

public class UserNotFoundException extends RuntimeException  {

    public UserNotFoundException() {
        this("El usuario no fue encontrado");
    }

    public UserNotFoundException(String message) {
        super(message);
    }
}
