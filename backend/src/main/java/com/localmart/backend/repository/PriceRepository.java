package com.localmart.backend.repository;

import com.localmart.backend.model.Price;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PriceRepository extends JpaRepository<Price, Long> {
    List<Price> findByProductId(Long productId); // Required method
}