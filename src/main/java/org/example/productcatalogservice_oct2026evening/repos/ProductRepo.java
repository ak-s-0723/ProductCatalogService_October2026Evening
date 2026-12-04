package org.example.productcatalogservice_oct2026evening.repos;

import org.example.productcatalogservice_oct2026evening.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepo extends JpaRepository<Product,Long> {

    Optional<Product> findById(Long id);

    List<Product> findByNameEquals(String query);
}
