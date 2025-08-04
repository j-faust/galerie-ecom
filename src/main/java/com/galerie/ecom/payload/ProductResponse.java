package com.galerie.ecom.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {

    private List<ProductDto> content;

    private Integer pageNumber;
    private Integer pageLimit;
    private Long totalElements;
    private Integer totalPages;
    private boolean lastPage;
}
