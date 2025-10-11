package com.example.demo.controller;


import com.example.demo.model.Period;
import com.example.demo.model.PeriodDTO;
import com.example.demo.service.PeriodService;
import com.example.demo.service.StaffService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController()
@RequestMapping("/api")
public class ClassRoomController {


    private final StaffService staffService;
    private final PeriodService periodService;
    public ClassRoomController(StaffService staffService,PeriodService periodService) {
        this.staffService=staffService;
        this.periodService=periodService;
    }
    @PostMapping("/")
    public ResponseEntity<?> periodInfo(@RequestBody PeriodDTO period) {
        return ResponseEntity.ok(periodService.save(period));
    }
}