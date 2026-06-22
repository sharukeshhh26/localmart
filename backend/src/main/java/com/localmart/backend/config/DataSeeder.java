package com.localmart.backend.config;

import com.localmart.backend.model.*;
import com.localmart.backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final VendorRepository vendorRepo;
    private final ProductRepository productRepo;
    private final PriceRepository priceRepo;
    private final ReviewRepository reviewRepo;

    @Override
    public void run(String... args) {
        if (vendorRepo.count() > 0) return;

        // Vendors
        Vendor v1 = vendorRepo.save(Vendor.builder().name("Rajan Kirana Store").category("Kirana").emoji("🛒")
                .address("12 Gandhi Nagar").distanceKm(0.4).trustScore(92).status("open")
                .rating(4.6).reviewCount(34).iotEnabled(true).lastSeen("2 min ago")
                .views(1240).colorBg("#FDECED").colorTxt("#E23744").build());

        Vendor v2 = vendorRepo.save(Vendor.builder().name("Meena Vegetables").category("Vegetables").emoji("🥦")
                .address("45 Market Street").distanceKm(0.7).trustScore(85).status("open")
                .rating(4.2).reviewCount(19).iotEnabled(false).lastSeen("manual")
                .views(890).colorBg("#E1F5EE").colorTxt("#0F6E56").build());

        // Products
        Product p1 = productRepo.save(Product.builder().name("Tomatoes").category("Vegetables").unit("kg").build());
        Product p2 = productRepo.save(Product.builder().name("Onions").category("Vegetables").unit("kg").build());

        // Prices
        List.of(
            Price.builder().vendor(v1).product(p1).price(45.0).build(),
            Price.builder().vendor(v2).product(p1).price(40.0).build(),
            Price.builder().vendor(v1).product(p2).price(28.0).build()
        ).forEach(priceRepo::save);

        // Reviews
        List.of(
            Review.builder().vendor(v1).username("Anitha K").rating(5).reviewText("Very fresh stock!").createdDate(LocalDate.now().minusDays(2)).build(),
            Review.builder().vendor(v2).username("Sunita R").rating(4).reviewText("Fresh veggies daily.").createdDate(LocalDate.now().minusDays(1)).build()
        ).forEach(reviewRepo::save);
    }
}