package com.bharath.jobtracker.company;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class DuplicateCompanyException extends RuntimeException {

    public DuplicateCompanyException(String name) {
        super("A company named '" + name + "' already exists");
    }
}