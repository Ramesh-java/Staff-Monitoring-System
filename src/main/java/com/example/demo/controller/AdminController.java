package com.example.demo.controller;

import com.example.demo.model.PeriodDTO;
import com.example.demo.service.PeriodService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class AdminController {

    private final PeriodService periodService;

    public AdminController(PeriodService periodService) {
        this.periodService = periodService;
    }

    @GetMapping("/admin")
    public String adminPage(Model model){
        List<PeriodDTO> periods = periodService.getPeriodDTOs();
        model.addAttribute("periods",periods);
        return "admin";
    }
}