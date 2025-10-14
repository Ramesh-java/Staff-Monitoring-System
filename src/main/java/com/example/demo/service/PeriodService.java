package com.example.demo.service;

import com.example.demo.model.Period;
import com.example.demo.model.PeriodDTO;
import com.example.demo.repository.PeriodRepository;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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

    public Period save(Map<String, Object> data) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        Period period = Period.builder()
                .time(LocalDateTime.parse((String) data.get("time"), dateTimeFormatter))
                .entryTime(LocalDateTime.parse((String) data.get("entryTime"), dateTimeFormatter))
                .exitTime(LocalDateTime.parse((String) data.get("exitTime"), dateTimeFormatter))
                .mobileSeconds((int) data.get("mobileSeconds"))
                .sittingSeconds((int) data.get("sittingSeconds"))
                .teachingSeconds((int) data.get("teachingSeconds"))
                .totalDurationInClass((int) data.get("totalDurationInClass"))
                .date(LocalDate.parse((String) data.get("date"), dateFormatter))
                .staffId(staffService.getStaffById(Long.valueOf(data.get("staffId").toString())))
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
