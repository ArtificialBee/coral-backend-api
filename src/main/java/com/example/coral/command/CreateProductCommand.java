package com.example.coral.command;

import com.example.coral.entity.ProductImage;
import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CreateProductCommand {
    private String name;
    private String sku;
    private String description;
    private String shortDescription;
    private Double price;
    private List<String> images;
}
