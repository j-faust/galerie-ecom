package com.galerie.ecom.payload;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CategoryResponse {
    private List<CategoryDTO> content;
    private Integer pageNumber;
    private Integer pageLimit;
    private Long totalElements;
    private Integer totalPages;
    private boolean lastPage;

}

