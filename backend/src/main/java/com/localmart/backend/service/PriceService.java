package com.localmart.backend.service;

import com.localmart.backend.model.Price;
import com.localmart.backend.repository.PriceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PriceService {

    private final PriceRepository priceRepo;

    public List<Price> getPricesByProduct(Long productId) {
        return priceRepo.findByProductId(productId);
    }

    public Price updatePrice(Price price) {
        return priceRepo.save(price);
    }
}