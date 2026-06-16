package com.gaming.exception;

public class GamingNotFoundException extends RuntimeException {
    public GamingNotFoundException(Long id) {
        super("Gaming with id " + id + " not found");
    }
}
