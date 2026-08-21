package com.nit.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;

import com.nit.dto.StudentDTO;

import com.nit.entity.Attendance;
import com.nit.entity.Student;

import com.nit.exception.StudentNotFoundException;

import com.nit.repository.AttendanceRepository;
import com.nit.repository.StudentRepository;

import com.nit.service.StudentService;


@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    private final AttendanceRepository attendanceRepository;


    public StudentServiceImpl(
            StudentRepository studentRepository,
            AttendanceRepository attendanceRepository) {

        this.studentRepository = studentRepository;

        this.attendanceRepository = attendanceRepository;

    }


    @Override
    public List<StudentDTO> getAllStudents() {

        return studentRepository.findAll()

                .stream()

                .map(this::convertToDTO)

                .toList();

    }


    @Override
    public StudentDTO getStudentById(Long id) {

        Student student =
                studentRepository.findById(id)

                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id: " + id));

        return convertToDTO(student);

    }


    @Override
    public StudentDTO addStudent(StudentDTO dto) {

        Student student = new Student();

        student.setRollNumber(dto.getRollNumber());

        student.setName(dto.getName());

        student.setEmail(dto.getEmail());

        student.setDepartment(dto.getDepartment());


        return convertToDTO(
                studentRepository.save(student));

    }


    @Override
    public StudentDTO updateStudent(
            Long id,
            StudentDTO dto) {

        Student student =
                studentRepository.findById(id)

                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id: " + id));


        student.setRollNumber(dto.getRollNumber());

        student.setName(dto.getName());

        student.setEmail(dto.getEmail());

        student.setDepartment(dto.getDepartment());


        return convertToDTO(
                studentRepository.save(student));

    }


    // ==========================================
    // DELETE STUDENT
    // DELETE ATTENDANCE FIRST
    // ==========================================

    @Override
    @Transactional
    public void deleteStudent(Long id) {

        // Find student
        Student student =
                studentRepository.findById(id)

                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id: " + id));


        // Find all attendance records
        // belonging to this student
        List<Attendance> attendanceRecords =
                attendanceRepository
                        .findByStudentId(id);


        // Delete attendance records first
        if (!attendanceRecords.isEmpty()) {

            attendanceRepository
                    .deleteAll(attendanceRecords);

        }


        // Now delete the student
        studentRepository.delete(student);

    }


    // ==========================================
    // CONVERT STUDENT TO DTO
    // ==========================================

    private StudentDTO convertToDTO(Student student) {

        StudentDTO dto = new StudentDTO();

        dto.setId(student.getId());

        dto.setRollNumber(
                student.getRollNumber());

        dto.setName(
                student.getName());

        dto.setEmail(
                student.getEmail());

        dto.setDepartment(
                student.getDepartment());


        return dto;

    }

}