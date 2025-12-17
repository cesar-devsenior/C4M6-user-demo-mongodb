package com.devsenior.cdiaz.user.exception;

public class UserAlreadyExistException extends RuntimeException {

    public UserAlreadyExistException() {
        super("El nombre de usuario ya se encuentra registrado");
    }
}
