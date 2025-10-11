package com.example.demo.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "period")
public class Period {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "staff_id")
    private Staff staff;

    private int sittingSeconds;
    private int mobileSeconds;
    private int teachingSeconds;
    private LocalTime entryTime;
    private LocalTime exitTime;
    private LocalDate date;
    private LocalTime time;


    private int totalDurationInClass;


    @PrePersist
    @PreUpdate
    public void calculateTeachingSeconds(){
        this.teachingSeconds = totalDurationInClass-(sittingSeconds+mobileSeconds);
        if (this.teachingSeconds<0) this.teachingSeconds=0;
    }
}
