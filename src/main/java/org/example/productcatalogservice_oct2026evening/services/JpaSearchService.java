package org.example.productcatalogservice_oct2026evening.services;

import org.example.productcatalogservice_oct2026evening.models.Product;
import org.example.productcatalogservice_oct2026evening.repos.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JpaSearchService implements ISearchService {

    @Autowired
    private ProductRepo productRepo;

    @Override
    public List<Product> searchProducts(String query, Integer pageSize, Integer pageNumber) {
        return productRepo.findByNameEquals(query);
    }
}
