package com.mainapp.dto;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
public class StudentDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Min(value = 1, message = "roll cannot be less than 1")
    @Max(value = 1000000, message = "roll cannot be more than 1000000")
    private int roll;

    @NotEmpty(message = "name cant be empty")
    @NotBlank(message = "name cant be blank")
    @Size(min = 2, max = 50, message = "invalid name length")
    @Pattern(regexp = "^[A-Za-z]+$", message = "name must contain only alphabet")
  
    private String name;

    @NotNull(message = "Date of birth cannot be null")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Past(message = "Date of birth must be a past date")
    private LocalDate dob;

    
    private String fatherName;

    @NotEmpty(message = "contact cant be empty")
    @NotBlank(message = "contact cant be blank")
    @Size(min = 2, max = 15, message = "invalid contact length")
    
    private String contact;

    @NotEmpty(message = "whatsapp cant be empty")
    @NotBlank(message = "whatsapp cant be blank")
    @Size(min = 2, max = 15, message = "invalid whatsapp length")
    
    private String whatsapp;

    @NotEmpty(message = "gmailId cant be empty")
    @NotBlank(message = "gmailId cant be blank")
    @Size(min = 2, max = 50, message = "invalid gmailId length")
   
    private String gmailId;   

    
    private String highestQualification;

    private LocalDate dateOfAdmission;

    private String nameofcollege;

    private String age;

    
    private String note;
}
