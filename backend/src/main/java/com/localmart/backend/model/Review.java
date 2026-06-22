package com.localmart.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "reviews")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="vendor_id")
    private Vendor vendor;

    private String username;

    private Integer rating;

    @Column(name="review_text", length=500)
    private String reviewText;

    @Column(name="created_date")
    private LocalDate createdDate = LocalDate.now();
}