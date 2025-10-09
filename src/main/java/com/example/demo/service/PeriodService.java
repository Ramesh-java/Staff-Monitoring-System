package com.example.demo.service;

import com.example.demo.model.Period;
import com.example.demo.repository.PeriodRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class PeriodService {

    private final PeriodRepository repository;
    private final StaffService staffService;
    public PeriodService(PeriodRepository repository,StaffService staffService) {
        this.repository=repository;
        this.staffService=staffService;
    }

    public Period save(Map<String,Object>data){
        Period period= Period.builder()
                .time((LocalDateTime)data.get("time"))
                .entryTime((LocalDateTime)data.get("entryTime"))
                .exitTime((LocalDateTime)data.get("exitTime"))
                .mobileSeconds((int)data.get("mobile_seconds"))
                .sittingSeconds((int)data.get("sitting_seconds"))
                .totalDurationInClass((int)data.get("total_duration_present"))
                .staffId(staffService.getStaffById((Long)data.get("staff_id")))
                .build();

        return repository.save(period);
    }
}
