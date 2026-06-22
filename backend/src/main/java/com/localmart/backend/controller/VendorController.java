package com.localmart.backend.controller;

import com.localmart.backend.model.Vendor;
import com.localmart.backend.service.VendorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vendors")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class VendorController {

    private final VendorService vendorService;

    // 🔥 Home screen → show all vendors
    @GetMapping
    public List<Vendor> getAllVendors() {
        return vendorService.getAllVendors();
    }

    // 🔥 Shop detail page
    @GetMapping("/{id}")
    public Vendor getVendor(@PathVariable Long id) {
        return vendorService.getVendorById(id)
                .orElseThrow(() -> new RuntimeException("Vendor not found"));
    }

    // 🔥 Category filter (UI filter buttons)
    @GetMapping("/category/{category}")
    public List<Vendor> getByCategory(@PathVariable String category) {
        return vendorService.getByCategory(category);
    }

    // 🔥 Distance filter (slider in UI)
    @GetMapping("/radius/{radius}")
    public List<Vendor> getByRadius(@PathVariable Double radius) {
        return vendorService.getVendorsByRadius(radius);
    }

    // 🔥 Add vendor (admin)
    @PostMapping
    public Vendor addVendor(@RequestBody Vendor vendor) {
        return vendorService.saveVendor(vendor);
    }

    // 🔥 Toggle open/closed (UI badge)
    @PutMapping("/{id}/toggle-status")
    public Vendor toggleStatus(@PathVariable Long id) {
        return vendorService.toggleStatus(id);
    }

    // 🔥 Track views (when user clicks shop)
    @PutMapping("/{id}/view")
    public Vendor incrementViews(@PathVariable Long id) {
        return vendorService.incrementViews(id);
    }
}