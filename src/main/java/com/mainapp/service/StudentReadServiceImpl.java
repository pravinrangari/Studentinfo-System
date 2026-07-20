package com.mainapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mainapp.dao.StudentReadRepository;
import com.mainapp.dto.StudentDTO;
import com.mainapp.model.StudentData;

import jakarta.validation.Valid;

@Service
public class StudentReadServiceImpl implements StudentReadService {

    @Autowired
    private StudentReadRepository studentReadRepository;

    @Override
    public List<StudentData> findAll() {
        return studentReadRepository.findAll();
    }

   // @Override 
  //  public StudentData findByRoll(int roll) {
   //     return studentReadRepository.findByRoll(roll);
   // }

    @Override
    public List<StudentData> findByName(String name) {
        return studentReadRepository.findByName(name);
    }

    @Override
    public StudentData findByContact(String contact) {
        return studentReadRepository.findByContact(contact);
    }

    @Override
    public List<StudentData> pendingFee() {
        return studentReadRepository.pendingFee();
    }

    @Override
    public List<StudentData> completedFee() {
        return studentReadRepository.completedFee();
    }

	@Override
	public StudentData addStudent(@Valid StudentDTO studentDTO) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public StudentData findByEmail(String email) {
		// TODO Auto-generated method stub
		return null;
	}

	 @Override
	public StudentData findByRoll(int roll) {
		// TODO Auto-generated method stub
		return null;
	}
}



