package org.example.productcatalogservice_oct2026evening.dtos;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SearchRequestDto {
    private String searchQuery;
    private Integer pageSize;
    private Integer pageNumber;
}
