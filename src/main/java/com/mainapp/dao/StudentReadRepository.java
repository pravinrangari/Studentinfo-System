package com.mainapp.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mainapp.model.StudentData;

public interface StudentReadRepository extends JpaRepository<StudentData, Long> {

    List<StudentData> findByName(String name);

    StudentData findByContact(String contact);

    @Query("SELECT s FROM StudentData s WHERE s.feeStatus = 'Pending'")
    List<StudentData> pendingFee();

    @Query("SELECT s FROM StudentData s WHERE s.feeStatus = 'Completed'")
    List<StudentData> completedFee();
}