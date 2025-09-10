package com.university.evaluation.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class AppealNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public AppealNotFoundException(String message) {
        super(message);
    }

    public AppealNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

}