package com.university.evaluation.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class EvaluationItemNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public EvaluationItemNotFoundException(String message) {
        super(message);
    }

    public EvaluationItemNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

}