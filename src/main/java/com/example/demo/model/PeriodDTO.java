package com.example.demo.model;


import lombok.*;

import java.time.LocalDate;

@Data
public class PeriodDTO {
    private String staffName;
    private char gender;
    private String entryTime;
    private String exitTime;
    private int totalDurationMin;
    private int sittingMin;
    private int mobileMin;
    private int teachingMin;
    private LocalDate date;
}