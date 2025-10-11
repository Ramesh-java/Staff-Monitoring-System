package com.example.demo.model;


import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
public class PeriodDTO {

    private Long staff_id;
    private String staff_name;
    private int sitting_seconds;
    private int mobile_seconds;
    private int teaching_seconds;
    private LocalTime entryTime;
    private LocalTime exitTime;
    private LocalDate date;
    private LocalTime time;
    private int total_duration_present;

    private char gender;

}

/*
{
  "staff_id": 1,
  "sitting_seconds": 300,
  "mobile_seconds": 120,
  "teaching_seconds": 1800,
  "entryTime": "2025-10-10T09:00:00",
  "exitTime": "2025-10-10T09:45:00",
  "date": "2025-10-10",
  "time": "2025-10-10T09:00:00",
  "total_duration_in_class": 2220
}
 */