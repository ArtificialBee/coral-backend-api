package com.example.coral.controllers.api;

import com.example.coral.command.CreateProductCommand;
import com.example.coral.dto.product.ProductDTO;
import com.example.coral.dto.product.ProductRequest;
import com.example.coral.dto.product.ProductResponse;
import com.example.coral.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/")
    public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody ProductRequest productRequest) {

        CreateProductCommand createProductCommand = mapProductRequestToCreateProductCommand(productRequest);

        return ResponseEntity.ok().body(productService.saveProduct(createProductCommand));
    }

    @GetMapping("/")
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        return  ResponseEntity.ok().body(productService.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok().body(productService.getProductById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteProductById(@PathVariable Long id) {
        Map<String, String> response = new HashMap<>();
        response.put("message", productService.deleteProductById(id));
        return ResponseEntity.ok().body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequest productRequest) {
        CreateProductCommand createProductCommand = mapProductRequestToCreateProductCommand(productRequest);
        ProductResponse productResponse = new ProductResponse(
                "Product succesfully updated",
                productService.updateProductById(id, createProductCommand));

        return ResponseEntity.ok().body(productResponse);
    }

    private CreateProductCommand mapProductRequestToCreateProductCommand(ProductRequest productRequest) {
        return CreateProductCommand.builder()
                .name(productRequest.getName())
                .sku(productRequest.getSku())
                .description(productRequest.getDescription())
                .shortDescription(productRequest.getShortDescription())
                .price(productRequest.getPrice())
                .images(productRequest.getImages())
                .build();
    }
}
