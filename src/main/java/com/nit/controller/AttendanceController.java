package com.nit.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nit.dto.AttendanceDTO;
import com.nit.dto.AttendanceRequestDTO;
import com.nit.service.AttendanceService;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(
            AttendanceService attendanceService) {

        this.attendanceService = attendanceService;
    }


    // ==========================================
    // MARK TODAY'S ATTENDANCE
    // ==========================================

    @PostMapping
    public ResponseEntity<AttendanceDTO>
    saveAttendance(
            @RequestBody AttendanceRequestDTO request) {

        return ResponseEntity.ok(
                attendanceService.saveAttendance(request));
    }


    // ==========================================
    // GET ATTENDANCE BY DATE
    // ==========================================

    @GetMapping
    public ResponseEntity<List<AttendanceDTO>>
    getAttendance(
            @RequestParam LocalDate date) {

        return ResponseEntity.ok(
                attendanceService
                        .getAttendanceByDate(date));
    }


    // ==========================================
    // GET STUDENT ATTENDANCE
    // ==========================================

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<AttendanceDTO>>
    getStudentAttendance(
            @PathVariable Long studentId) {

        return ResponseEntity.ok(
                attendanceService
                        .getStudentAttendance(studentId));
    }


    // ==========================================
    // EDIT EXISTING ATTENDANCE
    // ==========================================

    @PutMapping("/{id}")
    public ResponseEntity<AttendanceDTO>
    updateAttendance(
            @PathVariable Long id,
            @RequestBody AttendanceRequestDTO request) {

        return ResponseEntity.ok(
                attendanceService
                        .updateAttendance(id, request));
    }
}