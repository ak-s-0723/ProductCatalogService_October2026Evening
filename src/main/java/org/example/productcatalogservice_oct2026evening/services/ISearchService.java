package org.example.productcatalogservice_oct2026evening.services;

import org.example.productcatalogservice_oct2026evening.models.Product;

import java.util.List;

public interface ISearchService {
    List<Product> searchProducts(String query, Integer pageSize, Integer pageNumber);
}
