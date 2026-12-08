package com.projeto.biblioteca.exceptions;

public class AutorInvalidoException extends RuntimeException {
    public AutorInvalidoException(String message){
        super(message);
    }
}