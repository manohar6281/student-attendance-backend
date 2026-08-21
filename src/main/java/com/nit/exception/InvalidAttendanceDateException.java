package com.nit.exception;

public class InvalidAttendanceDateException
        extends RuntimeException {

    public InvalidAttendanceDateException(String message) {
        super(message);
    }
}