package com.localmart.backend.service;

import com.localmart.backend.model.Vendor;
import com.localmart.backend.repository.VendorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VendorService {

    private final VendorRepository vendorRepo;

    public List<Vendor> getAllVendors() {
        return vendorRepo.findAll();
    }

    public Optional<Vendor> getVendorById(Long id) {
        return vendorRepo.findById(id);
    }

    public List<Vendor> getVendorsByRadius(Double radius) {
        return vendorRepo.findByDistanceKmLessThanEqual(radius);
    }

    public Vendor toggleStatus(Long id) {
        Vendor v = vendorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Vendor not found: " + id));
        v.setStatus(v.getStatus().equals("open") ? "closed" : "open");
        return vendorRepo.save(v);
    }

    public Vendor incrementViews(Long id) {
        Vendor v = vendorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Vendor not found: " + id));
        v.setViews(v.getViews() + 1);
        return vendorRepo.save(v);
    }

    public Vendor saveVendor(Vendor vendor) {
        return vendorRepo.save(vendor);
    }

    public void deleteVendor(Long id) {
        vendorRepo.deleteById(id);
    }

    public List<Vendor> getByCategory(String category) {
        return vendorRepo.findByCategory(category);
    }
}