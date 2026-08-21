package com.nit.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;



@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class AttendanceDTO 
{
	@NonNull
    private Long id;
    private Long studentId;
    private String rollNumber;
    private String studentName;
    private LocalDate date;
    private String status;

   
}