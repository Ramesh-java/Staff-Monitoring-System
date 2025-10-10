package com.example.demo.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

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
    private Staff staffId;

    private int sittingSeconds;
    private int mobileSeconds;
    private int teachingSeconds;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private LocalDate date;
    private LocalDateTime time;


    private int totalDurationInClass;


    @PrePersist
    @PreUpdate
    public void calculateTeachingSeconds(){
        this.teachingSeconds = totalDurationInClass-(sittingSeconds+mobileSeconds);
        if (this.teachingSeconds<0) this.teachingSeconds=0;
    }
}
