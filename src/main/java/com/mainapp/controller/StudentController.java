package com.mainapp.controller;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import com.mainapp.dto.StudentDTO;
import com.mainapp.model.StudentData;
import com.mainapp.service.StudentCreateService;
import com.mainapp.service.StudentDeleteService;
import com.mainapp.service.StudentReadService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentCreateService studentCreateService;

    @Autowired
    private StudentReadService studentReadService;

    @Autowired
    private StudentDeleteService studentDeleteService;

    // Add Student
    @PostMapping("/addStudent")
    public ResponseEntity<?> addStudent(@Valid @RequestBody StudentDTO studentDTO, BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            HashMap<String, String> errors = new HashMap<>();
            for (FieldError error : bindingResult.getFieldErrors()) {
                errors.put(error.getField(), error.getDefaultMessage());
            }
            return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
        }

        StudentData studentData = studentCreateService.addStudent(studentDTO);
        return new ResponseEntity<>(studentData, HttpStatus.CREATED);
    }
    

    // Get all students
    @GetMapping("/read/all")
    public List<StudentData> getAllStudents() {
        return studentReadService.findAll();
    }

    // Get student by roll number
  //  @GetMapping("/roll/roll/{roll}")
  //  public StudentData getStudentByRoll(@PathVariable int roll) {
   //     return studentReadService.findByRoll(roll);
   // }

    // Get students by name
    @GetMapping("/read/name/{name}")
    public List<StudentData> getStudentsByName(@PathVariable String name) {
        return studentReadService.findByName(name);
    }
    
 // Delete Student
 //   @DeleteMapping("/delete/{id}")
 //   public ResponseEntity<String> deleteStudent(@PathVariable Long id) {

  //      studentDeleteService.deleteStudent(id);

   //     return new ResponseEntity<>("Student deleted successfully", HttpStatus.OK);
//    }

    // Get student by contact
    @GetMapping("/read/contact/{contact}")
    public StudentData getStudentByContact(@PathVariable String contact) {
        return studentReadService.findByContact(contact);
    }
}
