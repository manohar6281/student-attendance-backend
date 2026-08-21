package com.nit.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.nit.entity.Attendance;


public interface AttendanceRepository
        extends JpaRepository<Attendance, Long> {


    List<Attendance> findByDate(
            LocalDate date);


    List<Attendance> findByStudentId(
            Long studentId);


    @Query(
        "SELECT a FROM Attendance a " +
        "WHERE a.student.id = :studentId " +
        "AND a.date = :date"
    )
    List<Attendance> findByStudentIdAndDate(
            Long studentId,
            LocalDate date);


    long countByDateAndStatus(
            LocalDate date,
            String status);

}