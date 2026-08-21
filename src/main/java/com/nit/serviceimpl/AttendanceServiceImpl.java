package com.nit.serviceimpl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.nit.dto.AttendanceDTO;
import com.nit.dto.AttendanceRequestDTO;
import com.nit.entity.Attendance;
import com.nit.entity.Student;
import com.nit.exception.AttendanceNotFoundException;
import com.nit.exception.InvalidAttendanceDateException;
import com.nit.exception.StudentNotFoundException;
import com.nit.repository.AttendanceRepository;
import com.nit.repository.StudentRepository;
import com.nit.service.AttendanceService;

@Service
public class AttendanceServiceImpl
        implements AttendanceService {

    private final AttendanceRepository attendanceRepository;

    private final StudentRepository studentRepository;

    public AttendanceServiceImpl(
            AttendanceRepository attendanceRepository,
            StudentRepository studentRepository) {

        this.attendanceRepository = attendanceRepository;
        this.studentRepository = studentRepository;
    }

    // ==========================================
    // MARK ATTENDANCE
    // ONLY TODAY IS ALLOWED
    // ==========================================

    @Override
    public AttendanceDTO saveAttendance(
            AttendanceRequestDTO request) {

        LocalDate today = LocalDate.now();

        // Prevent future dates
        if (request.getDate() == null) {
            throw new InvalidAttendanceDateException(
                    "Attendance date is required");
        }

        // Only today's date is allowed for new attendance
        if (!request.getDate().equals(today)) {

            throw new InvalidAttendanceDateException(
                    "Attendance can only be marked for today: "
                    + today);
        }

        Student student =
                studentRepository
                        .findById(request.getStudentId())
                        .orElseThrow(() ->
                                new StudentNotFoundException(
                                        "Student not found"));

        List<Attendance> existing =
                attendanceRepository
                        .findByStudentIdAndDate(
                                request.getStudentId(),
                                request.getDate());

        Attendance attendance;

        if (!existing.isEmpty()) {

            // If today's attendance already exists,
            // update it instead of creating another record.
            attendance = existing.get(0);

        } else {

            attendance = new Attendance();
        }

        attendance.setStudent(student);
        attendance.setDate(today);
        attendance.setStatus(request.getStatus());

        return convertToDTO(
                attendanceRepository.save(attendance));
    }


    // ==========================================
    // UPDATE EXISTING ATTENDANCE
    // OLD RECORDS CAN BE EDITED
    // ==========================================

    @Override
    public AttendanceDTO updateAttendance(
            Long id,
            AttendanceRequestDTO request) {

        Attendance attendance =
                attendanceRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new AttendanceNotFoundException(
                                        "Attendance record not found"));

        // Make sure the date cannot be changed
        // while editing an old record.
        if (request.getDate() != null
                && !attendance.getDate()
                        .equals(request.getDate())) {

            throw new InvalidAttendanceDateException(
                    "Attendance date cannot be changed");
        }

        // Only change status.
        attendance.setStatus(request.getStatus());

        return convertToDTO(
                attendanceRepository.save(attendance));
    }


    // ==========================================
    // GET ATTENDANCE BY DATE
    // ==========================================

    @Override
    public List<AttendanceDTO> getAttendanceByDate(
            LocalDate date) {

        if (date == null) {

            throw new InvalidAttendanceDateException(
                    "Date is required");
        }

        LocalDate today = LocalDate.now();

        // ==========================================
        // FUTURE DATE
        // ==========================================

        if (date.isAfter(today)) {

            throw new InvalidAttendanceDateException(
                    "Future dates are not allowed");
        }

        List<Attendance> records =
                attendanceRepository
                        .findByDate(date);

        // ==========================================
        // PAST DATE WITH NO RECORDS
        // ==========================================

        if (date.isBefore(today)
                && records.isEmpty()) {

            throw new InvalidAttendanceDateException(
                    "No attendance records found for "
                    + date);
        }

        // ==========================================
        // TODAY OR PAST DATE WITH RECORDS
        // ==========================================

        return records
                .stream()
                .map(this::convertToDTO)
                .toList();
    }


    // ==========================================
    // GET STUDENT ATTENDANCE
    // ==========================================

    @Override
    public List<AttendanceDTO> getStudentAttendance(
            Long studentId) {

        List<Attendance> records =
                attendanceRepository
                        .findByStudentId(studentId);

        if (records.isEmpty()) {

            throw new AttendanceNotFoundException(
                    "No attendance records found");
        }

        return records
                .stream()
                .map(this::convertToDTO)
                .toList();
    }


    // ==========================================
    // CONVERT ENTITY TO DTO
    // ==========================================

    private AttendanceDTO convertToDTO(
            Attendance attendance) {

        AttendanceDTO dto =
                new AttendanceDTO();

        dto.setId(attendance.getId());

        dto.setStudentId(
                attendance.getStudent().getId());

        dto.setRollNumber(
                attendance.getStudent().getRollNumber());

        dto.setStudentName(
                attendance.getStudent().getName());

        dto.setDate(attendance.getDate());

        dto.setStatus(attendance.getStatus());

        return dto;
    }
}