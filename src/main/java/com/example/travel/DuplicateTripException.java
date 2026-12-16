package com.example.travel;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class DuplicateTripException extends RuntimeException {

    public DuplicateTripException(int id) {
        super("Trip already exists: " + id);
    }
}
