package com.mainapp.service;

import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mainapp.dao.StudentCreateRepository;
import com.mainapp.dto.StudentDTO;
import com.mainapp.model.StudentData;

import jakarta.annotation.PostConstruct;

//import jakarta.annotation.PostConstruct;

@Service
public class StudentCreateServiceImpl implements StudentCreateService {

    @Autowired
    private StudentCreateRepository studentCreateRepository;

    @Autowired
    private ModelMapper modelMapper;

    // Configure ModelMapper to skip ID during mapping
    @PostConstruct
    public void configureModelMapper() {
        modelMapper.addMappings(new PropertyMap<StudentDTO, StudentData>() {
            @Override
            protected void configure() {
                skip().setId(null); // avoid overriding auto-generated ID
            }
        });
    }

    @Override
    public StudentData addStudent(StudentDTO studentDTO) {
        // Map DTO to Entity
        StudentData studentData = modelMapper.map(studentDTO, StudentData.class);

        // Save to database
        return studentCreateRepository.save(studentData);
    }
}

