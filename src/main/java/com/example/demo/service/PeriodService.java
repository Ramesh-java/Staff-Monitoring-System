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

    public Period save(Map<String,Object>data){
        Period period= Period.builder()
                .time((LocalDateTime)data.get("time"))
                .entryTime((LocalDateTime)data.get("entryTime"))
                .exitTime((LocalDateTime)data.get("exitTime"))
                .mobileSeconds((int)((double)data.get("mobile_seconds")))
                .teachingSeconds((int)((double)data.get("teaching_seconds")))
                .sittingSeconds((int)((double)data.get("sitting_seconds")))
                .totalDurationInClass((int)((double)data.get("total_duration_present")))
                .staffId(staffService.getStaffById((Long)data.get("staff_id")))
                .build();
        return repository.save(period);
    }

    public void savePeriod(Period period){
        repository.save(period);
    }

    public List<PeriodDTO> getPeriodDTOs() {
        List<Period> periods = repository.findAll();

        return periods.stream().map(period -> {
            PeriodDTO dto = new PeriodDTO();
            dto.setStaffName(period.getStaffId().getName());
            dto.setGender(period.getStaffId().getGender());
            dto.setEntryTime(period.getEntryTime().toLocalTime().toString());
            dto.setExitTime(period.getExitTime().toLocalTime().toString());
            dto.setSittingMin((int) round(period.getSittingSeconds() / 60.0));
            dto.setMobileMin((int) round(period.getMobileSeconds() / 60.0));
            dto.setTeachingMin((int) round(period.getTeachingSeconds() / 60.0));
            dto.setTotalDurationMin((int) round(period.getTotalDurationInClass() / 60.0));
            dto.setDate(period.getDate());
            return dto;
        }).toList();
    }


}
