package com.localmart.backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "prices")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Price {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="vendor_id")
    private Vendor vendor;

    @ManyToOne
    @JoinColumn(name="product_id")
    private Product product;

    private Double price;
    private Boolean inStock = true;
}