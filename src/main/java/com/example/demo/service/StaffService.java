package com.example.demo.service;

import com.example.demo.model.Staff;
import com.example.demo.repository.StaffRepository;
import org.springframework.stereotype.Service;

@Service
public class StaffService {

    private final StaffRepository repository;

    public StaffService(StaffRepository repository){
        this.repository=repository;
    }

    public Staff getStaffById(Long id){
        return repository.findById(id).orElse(null);
    }


    public void save(Staff staff) {
        repository.save(staff);
    }
}
