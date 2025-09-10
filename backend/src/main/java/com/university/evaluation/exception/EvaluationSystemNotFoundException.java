package com.university.evaluation.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class EvaluationSystemNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public EvaluationSystemNotFoundException(String message) {
        super(message);
    }

    public EvaluationSystemNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

}