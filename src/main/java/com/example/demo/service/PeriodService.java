package com.example.demo.service;

import com.example.demo.model.Period;
import com.example.demo.model.PeriodDTO;
import com.example.demo.model.Staff;
import com.example.demo.model.Violation;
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
    private final ViolationService violationService;
    public PeriodService(PeriodRepository repository,StaffService staffService,ViolationService violationService) {
        this.repository=repository;
        this.staffService=staffService;
        this.violationService=violationService;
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

        repository.save(period);
        //violation check
        //each period =3min
        // if the staff use mobile for more than 15% of total time , it counts as a violation
        double mobileUsagePercentage= (double) periodDTO.getMobile_seconds() /periodDTO.getTotal_duration_present();
        boolean isViolatedByMobile=mobileUsagePercentage>=0.25;
        double seatedPositionPercentage=(double) periodDTO.getSitting_seconds() /periodDTO.getTotal_duration_present();
        boolean isViolatedBySitting=seatedPositionPercentage>0.30;

        double teachingDurationPercentage=(double) periodDTO.getTeaching_seconds()/periodDTO.getTotal_duration_present();
        boolean isViolatedByTeaching=teachingDurationPercentage<0.30;
        if (isViolatedByMobile){
            Staff staff=staffService.getStaffById(periodDTO.getStaff_id());
            staff.setViolationCount(staff.getViolationCount()+1);
            staffService.save(staff);
            Violation violation=Violation.builder()
                    .staff(staffService.getStaffById(periodDTO.getStaff_id()))
                    .reason("")
                    .type("Mobile usage")
                    .period(period)
                    .timestamp(period.getTime())
                    .date(period.getDate())
                    .build();
            violationService.save(violation);
        }  if (isViolatedBySitting) {
            Staff staff=staffService.getStaffById(periodDTO.getStaff_id());
            staff.setViolationCount(staff.getViolationCount()+1);
            staffService.save(staff);
            Violation violation=Violation.builder()
                    .staff(staffService.getStaffById(periodDTO.getStaff_id()))
                    .reason("")
                    .type("Seated for too long")
                    .period(period)
                    .timestamp(period.getTime())
                    .date(period.getDate())
                    .build();
            violationService.save(violation);
        }  if (isViolatedByTeaching) {
            Staff staff=staffService.getStaffById(periodDTO.getStaff_id());
            staff.setViolationCount(staff.getViolationCount()+1);
            staffService.save(staff);
            Violation violation=Violation.builder()
                    .staff(staffService.getStaffById(periodDTO.getStaff_id()))
                    .reason("")
                    .type("No minimum interaction")
                    .period(period)
                    .timestamp(period.getTime())
                    .date(period.getDate())
                    .build();
            violationService.save(violation);
        }


        return  (period);
    }
    
    public void savePeriod(Period period){
        repository.save(period);
    }

    public List<PeriodDTO> getPeriodDTOs() {
        List<Period> periods = repository.findAll();

        return periods.stream().map(period -> PeriodDTO.builder()
                .staff_id(period.getStaff().getId())
                .staff_name(period.getStaff().getName())
                .gender(period.getStaff().getGender())
                .sitting_seconds(period.getSittingSeconds()/60)
                .mobile_seconds(period.getMobileSeconds()/60)
                .teaching_seconds(period.getTeachingSeconds()/60)
                .entryTime(period.getEntryTime())
                .exitTime(period.getExitTime())
                .date(period.getDate())
                .time(period.getTime())
                .total_duration_present(period.getTotalDurationInClass()/60)
                .build()).toList();
    }
}