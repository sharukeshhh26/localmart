package com.localmart.backend.controller;

import com.localmart.backend.model.Price;
import com.localmart.backend.service.PriceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prices")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class PriceController {

    private final PriceService service;

    @GetMapping("/product/{productId}")
    public List<Price> getPrices(@PathVariable Long productId) {
        return service.getPricesByProduct(productId);
    }

    @PostMapping
    public Price update(@RequestBody Price price) {
        return service.updatePrice(price);
    }
}