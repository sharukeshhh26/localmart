package com.localmart.backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vendors")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vendor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String category;
    private String emoji;
    private String address;

    @Column(name = "distance_km")
    private Double distanceKm;

    @Column(name = "trust_score")
    private Integer trustScore;

    private String status = "open";
    private Double rating;
    
    @Column(name = "review_count")
    private Integer reviewCount = 0;

    @Column(name = "iot_enabled")
    private Boolean iotEnabled = false;

    @Column(name = "last_seen")
    private String lastSeen;

    private Integer views = 0;

    private String colorBg;
    private String colorTxt;
}