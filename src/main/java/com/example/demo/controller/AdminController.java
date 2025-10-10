package com.example.demo.controller;

import com.example.demo.model.Period;
import com.example.demo.model.PeriodDTO;
import com.example.demo.model.Staff;
import com.example.demo.service.PeriodService;
import com.example.demo.service.StaffService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Controller
public class AdminController {

    private final PeriodService periodService;
    private final StaffService staffService;

    public AdminController(PeriodService periodService, StaffService staffService) {
        this.periodService = periodService;
        this.staffService = staffService;
    }

    @GetMapping("/admin")
    public String adminPage(Model model){
        List<PeriodDTO> periods = periodService.getPeriodDTOs();
        model.addAttribute("periods",periods);
        return "admin";
    }

    @PostMapping("/insert")
    @ResponseBody
    public String insertPeriod(){
        Staff staff = staffService.getStaffById(1L);
        Period period = new Period();
        period.setSittingSeconds(1800);
        period.setMobileSeconds(1700);
        period.setEntryTime(LocalDateTime.of(LocalDate.now(), java.time.LocalTime.of(10, 0)));
        period.setExitTime(LocalDateTime.of(LocalDate.now(), java.time.LocalTime.of(11, 0)));
        period.setDate(LocalDate.now());
        period.setTime(LocalDateTime.now());
        period.setTotalDurationInClass(3600);
        period.setStaffId(staff);
        periodService.savePeriod(period);
        return "Period data's inserted successfully";
    }
}
