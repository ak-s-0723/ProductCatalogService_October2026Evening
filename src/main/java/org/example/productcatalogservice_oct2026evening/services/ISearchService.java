package org.example.productcatalogservice_oct2026evening.services;

import org.example.productcatalogservice_oct2026evening.dtos.SortParam;
import org.example.productcatalogservice_oct2026evening.models.Product;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ISearchService {
    Page<Product> searchProducts(String query, Integer pageSize, Integer pageNumber, List<SortParam> sortParamList);
}
