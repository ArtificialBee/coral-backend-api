package com.example.coral.dto.product;

import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class ProductDTO {
    private Long id;
    private String name;
    private String sku;
    private String shortDescription;
    private String description;
    private Double price;
    private List<String> imageUrls;
}
