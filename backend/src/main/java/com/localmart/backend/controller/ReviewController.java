package com.localmart.backend.controller;

import com.localmart.backend.model.Review;
import com.localmart.backend.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping("/vendor/{vendorId}")
    public List<Review> getByVendor(@PathVariable Long vendorId) {
        return reviewService.getReviewsByVendor(vendorId);
    }

    @PostMapping("/vendor/{vendorId}")
    public Review addReview(@PathVariable Long vendorId, @RequestBody Review review) {
        return reviewService.addReview(vendorId, review);
    }
}