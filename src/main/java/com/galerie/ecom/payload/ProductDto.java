package com.galerie.ecom.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {
    private Long productId;
    private String productName;
    private String productImage;
    private Integer productQuantity;
    private String productDescription;
    private double price;
    private double discount;
    private double specialPrice;
}
