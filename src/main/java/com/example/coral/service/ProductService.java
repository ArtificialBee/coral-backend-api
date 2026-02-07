package com.example.coral.service;

import com.example.coral.command.CreateProductCommand;
import com.example.coral.command.CreateUserCommand;
import com.example.coral.dto.product.ProductDTO;
import com.example.coral.dto.product.ProductResponse;
import com.example.coral.entity.Product;
import com.example.coral.entity.ProductImage;
import com.example.coral.exception.ResourceNotFoundException;
import com.example.coral.exception.SkuAlreadyExistsException;
import com.example.coral.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    @Transactional
    public ProductResponse saveProduct(CreateProductCommand createProductCommand) {
        //First check does a product with the same SKU exists in the DB
        if(productRepository.existsBySku(createProductCommand.getSku())) {
            throw new SkuAlreadyExistsException("Product with SKU: " + createProductCommand.getSku() + " already exists. Please use another SKU value!");
        }

        //Transform command to the real Project entity
        Product product = mapToEntity(createProductCommand);

        //Writing the product to the DB
        Product savedProduct = productRepository.save(product);

        //Returning product response to controller
        return ProductResponse.builder()
                .message("Product successfully added")
                .product(mapToDTO(savedProduct))
                .build();
    }

    public List<ProductDTO> getAllProducts(){
        List<Product> products = productRepository.findAll();
        List<ProductDTO> productDTOs = new ArrayList<>();
        for(Product product : products) {
            productDTOs.add(mapToDTO(product));
        }
        return productDTOs;
    }

    public ProductDTO getProductById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Product not found with id: " + id));
        return mapToDTO(product);
    }

    public String deleteProductById(Long id) {
        if(!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
        return "Product successfully deleted";
    }

    @Transactional
    public ProductDTO updateProductById(Long id, CreateProductCommand createProductCommand) {
        Product product = productRepository.findById(id)
                .orElseThrow(
                        ()-> new ResourceNotFoundException("Product not found with id: " + id)
                );
        if(!product.getSku().equals(createProductCommand.getSku())) {
            if(productRepository.existsBySku(createProductCommand.getSku())) {
                throw new SkuAlreadyExistsException("Use different SKU value");
            }
        }

        product.getImages().clear();

        List<ProductImage> productImages = mapUrlsToProductImages(createProductCommand.getImages(), product);

        product.setName(createProductCommand.getName());
        product.setDescription(createProductCommand.getDescription());
        product.setShortDescription(createProductCommand.getShortDescription());
        product.setPrice(createProductCommand.getPrice());
        product.setSku(createProductCommand.getSku());

        product.getImages().addAll(productImages);

        return mapToDTO(productRepository.save(product));

    }

    //HELPERS
    private Product mapToEntity(CreateProductCommand createProductCommand) {

        Product product = Product.builder()
                .name(createProductCommand.getName())
                .sku(createProductCommand.getSku())
                .description(createProductCommand.getDescription())
                .shortDescription(createProductCommand.getShortDescription())
                .price(createProductCommand.getPrice())
                .build();

        if(createProductCommand.getImages() != null) {
            mapUrlsToProductImages(createProductCommand.getImages(), product);
        }

        return product;
    }

    private ProductDTO mapToDTO(Product savedProduct) {
        //Making a response object
        List<String> images = new ArrayList<>();
        for(ProductImage productImage : savedProduct.getImages()){
            images.add(productImage.getImageUrl());
        }

        return ProductDTO.builder()
                .id(savedProduct.getId())
                .name(savedProduct.getName())
                .sku(savedProduct.getSku())
                .shortDescription(savedProduct.getShortDescription())
                .description(savedProduct.getDescription())
                .price(savedProduct.getPrice())
                .imageUrls(images)
                .build();
    }

    private List<ProductImage> mapUrlsToProductImages(List<String> urls, Product product) {
        List<ProductImage> productImages = new ArrayList<>();
        for(String url : urls){
            ProductImage productImage = ProductImage.builder()
                    .imageUrl(url)
                    .product(product)
                    .build();
            productImages.add(productImage); //Adding a product to all images
        }
        product.getImages().clear(); //Removing old images from list
        product.getImages().addAll(productImages); //Adding all related images to product
        return productImages;
    }

}
