package com.mainapp.service;

import com.mainapp.dto.StudentDTO;
import com.mainapp.model.StudentData;

public interface StudentCreateService {
    StudentData addStudent(StudentDTO studentDTO);
}
