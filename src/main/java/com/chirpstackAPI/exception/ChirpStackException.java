package com.chirpstackAPI.exception;

import org.springframework.http.HttpStatus;

public class ChirpStackException extends RuntimeException {

    private final HttpStatus status;

    public ChirpStackException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
