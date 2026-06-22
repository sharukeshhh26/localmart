package com.localmart.backend.service;

import com.localmart.backend.model.Review;
import com.localmart.backend.model.Vendor;
import com.localmart.backend.repository.ReviewRepository;
import com.localmart.backend.repository.VendorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepo;
    private final VendorRepository vendorRepo;

    // 🔥 Get reviews for a vendor (latest first)
    public List<Review> getReviewsByVendor(Long vendorId) {
        Vendor vendor = vendorRepo.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        return reviewRepo.findByVendorOrderByCreatedDateDesc(vendor);
    }

    // 🔥 Add a review for a vendor
    public Review addReview(Long vendorId, Review review) {

        Vendor vendor = vendorRepo.findById(vendorId)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        // Attach vendor object
        review.setVendor(vendor);

        Review saved = reviewRepo.save(review);

        // Update vendor stats
        updateVendorStats(vendor);

        return saved;
    }

    // 🔥 Update rating & review count
    private void updateVendorStats(Vendor vendor) {

        List<Review> reviews = reviewRepo.findByVendorOrderByCreatedDateDesc(vendor);

        int total = reviews.size();

        double avg = reviews.stream()
                .mapToInt(Review::getRating)
                .average()
                .orElse(0.0);

        vendor.setRating(avg);
        vendor.setReviewCount(total);

        vendorRepo.save(vendor);
    }
}