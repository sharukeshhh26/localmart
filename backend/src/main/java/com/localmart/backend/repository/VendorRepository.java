package com.localmart.backend.repository;

import com.localmart.backend.model.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VendorRepository extends JpaRepository<Vendor, Long> {

    // Find all vendors in a specific category
    List<Vendor> findByCategory(String category);

    // Find all vendors within a radius (distance in km)
    List<Vendor> findByDistanceKmLessThanEqual(Double radius);

    // Find all vendors by status (open, closed, pending)
    List<Vendor> findByStatus(String status);
}