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
}