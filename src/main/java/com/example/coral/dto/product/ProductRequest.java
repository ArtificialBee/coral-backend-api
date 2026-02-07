package com.example.coral.dto.product;

import com.example.coral.entity.ProductImage;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@Getter
public class ProductRequest {

    @NotBlank(message = "SKU must be valid string")
    private String sku;

    @NotBlank(message = "Product name must be valid string")
    private String name;

    private String description;

    @Size(max = 255, message = "Short description must be under 255 charachers")
    private String shortDescription;

    @NotNull(message = "Price must be defined")
    @PositiveOrZero(message = "Price cannot be negative")
    private Double price;


    private List<String> images;
}
