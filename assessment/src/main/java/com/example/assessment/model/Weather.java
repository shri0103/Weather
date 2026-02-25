package com.example.assessment.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Weather {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;
    private Double temperature;
    private Double humidity;
    private Double windSpeed;
}