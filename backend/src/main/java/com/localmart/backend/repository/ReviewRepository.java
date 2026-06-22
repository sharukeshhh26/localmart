package com.localmart.backend.repository;

import com.localmart.backend.model.Review;
import com.localmart.backend.model.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    // ✅ Finds all reviews for a given vendor object, latest first
    List<Review> findByVendorOrderByCreatedDateDesc(Vendor vendor);
}