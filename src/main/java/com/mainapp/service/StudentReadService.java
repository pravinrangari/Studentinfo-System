package com.mainapp.service;

import java.util.List;

import com.mainapp.dto.StudentDTO;
import com.mainapp.model.StudentData;

import jakarta.validation.Valid;

public interface StudentReadService {
    List<StudentData> findAll();
    StudentData findByRoll(int roll);
    List<StudentData> findByName(String name);
    StudentData findByContact(String contact);
    List<StudentData> pendingFee();
    List<StudentData> completedFee();
	StudentData addStudent(@Valid StudentDTO studentDTO);
	StudentData findByEmail(String email);
}
