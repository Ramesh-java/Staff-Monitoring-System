package com.example.demo.service;

import com.example.demo.model.Period;
import com.example.demo.model.PeriodDTO;
import com.example.demo.repository.PeriodRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static java.lang.Math.*;

@Service
public class PeriodService {

    private final PeriodRepository repository;
    private final StaffService staffService;
    public PeriodService(PeriodRepository repository,StaffService staffService) {
        this.repository=repository;
        this.staffService=staffService;
    }

    /*
    private Long staff_id;
    private int sitting_seconds;
    private int mobile_seconds;
    private int teaching_seconds;
    private LocalTime entryTime;
    private LocalTime exitTime;
    private LocalDate date;
    private LocalTime time;
    private int total_duration_present;
     */

    public Period save(PeriodDTO periodDTO){
        Period period=Period.builder()
                .staff(staffService.getStaffById(periodDTO.getStaff_id()))
                .sittingSeconds(periodDTO.getSitting_seconds())
                .mobileSeconds(periodDTO.getMobile_seconds())
                .entryTime(periodDTO.getEntryTime())
                .exitTime(periodDTO.getExitTime())
                .date(periodDTO.getDate())
                .time(periodDTO.getTime())
                .totalDurationInClass(periodDTO.getTotal_duration_present())
                .build();
        return  repository.save(period);
    }
    
    public void savePeriod(Period period){
        repository.save(period);
    }

    public List<PeriodDTO> getPeriodDTOs() {
        List<Period> periods = repository.findAll();

        return periods.stream().map(period -> PeriodDTO.builder()
                .staff_id(period.getStaff().getId())
                .sitting_seconds(period.getSittingSeconds())
                .mobile_seconds(period.getMobileSeconds())
                .entryTime(period.getEntryTime())
                .exitTime(period.getExitTime())
                .date(period.getDate())
                .time(period.getTime())
                .total_duration_present(period.getTotalDurationInClass())
                .build()).toList();
    }


}
