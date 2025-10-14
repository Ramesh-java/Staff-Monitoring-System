package com.example.demo.controller;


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
    public ResponseEntity<String> periodInfo(@RequestBody Map<String,Object> data){
        periodService.save(data);

        return ResponseEntity.ok("Success");
    }


   /// @GetMapping("/")
}
