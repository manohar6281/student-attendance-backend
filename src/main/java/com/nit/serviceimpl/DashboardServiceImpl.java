package com.nit.serviceimpl;



import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.nit.dto.DashboardDTO;
import com.nit.repository.AttendanceRepository;
import com.nit.repository.StudentRepository;
import com.nit.service.DashboardService;

@Service
public class DashboardServiceImpl
        implements DashboardService {

    private final StudentRepository studentRepository;
    private final AttendanceRepository attendanceRepository;

    public DashboardServiceImpl(
            StudentRepository studentRepository,
            AttendanceRepository attendanceRepository) {

        this.studentRepository = studentRepository;
        this.attendanceRepository = attendanceRepository;
    }

    @Override
    public DashboardDTO getDashboard() {

        LocalDate today = LocalDate.now();

        long totalStudents =
                studentRepository.count();

        long present =
                attendanceRepository
                        .countByDateAndStatus(
                                today,
                                "PRESENT");

        long absent =
                attendanceRepository
                        .countByDateAndStatus(
                                today,
                                "ABSENT");

        return new DashboardDTO(
                totalStudents,
                present,
                absent
        );
    }
}