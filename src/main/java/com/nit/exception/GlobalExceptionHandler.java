package com.nit.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<?> studentNotFound(
            StudentNotFoundException ex) {

        return createResponse(
                HttpStatus.NOT_FOUND,
                ex.getMessage());
    }


    @ExceptionHandler(AttendanceNotFoundException.class)
    public ResponseEntity<?> attendanceNotFound(
            AttendanceNotFoundException ex) {

        return createResponse(
                HttpStatus.NOT_FOUND,
                ex.getMessage());
    }


    // ==========================================
    // INVALID ATTENDANCE DATE
    // ==========================================

    @ExceptionHandler(InvalidAttendanceDateException.class)
    public ResponseEntity<?> invalidAttendanceDate(
            InvalidAttendanceDateException ex) {

        return createResponse(
                HttpStatus.BAD_REQUEST,
                ex.getMessage());
    }


    // ==========================================
    // COMMON RESPONSE
    // ==========================================

    private ResponseEntity<?> createResponse(
            HttpStatus status,
            String message) {

        Map<String, Object> response =
                new HashMap<>();

        response.put(
                "timestamp",
                LocalDateTime.now());

        response.put(
                "status",
                status.value());

        response.put(
                "message",
                message);

        return new ResponseEntity<>(
                response,
                status);
    }
}