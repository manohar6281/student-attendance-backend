package com.nit.service;

import java.time.LocalDate;
import java.util.List;

import com.nit.dto.AttendanceDTO;
import com.nit.dto.AttendanceRequestDTO;

public interface AttendanceService {

    AttendanceDTO saveAttendance(
            AttendanceRequestDTO request);

    AttendanceDTO updateAttendance(
            Long id,
            AttendanceRequestDTO request);

    List<AttendanceDTO> getAttendanceByDate(
            LocalDate date);

    List<AttendanceDTO> getStudentAttendance(
            Long studentId);
}