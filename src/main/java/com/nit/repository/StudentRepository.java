package com.nit.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nit.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> 
{
	 Optional<Student> findByRollNumber(String rollNumber);
}
