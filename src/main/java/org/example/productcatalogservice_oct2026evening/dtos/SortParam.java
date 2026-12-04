package org.example.productcatalogservice_oct2026evening.dtos;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SortParam {
    private String paramName;
    private SortType sortType;
}
