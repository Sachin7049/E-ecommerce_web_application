package com.sachin.e_commerce.controller;

import com.sachin.e_commerce.Service.ProductService;
import com.sachin.e_commerce.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductContoller {

    @Autowired
    private ProductService service;


    @GetMapping
    public ResponseEntity<String> apiRoot() {
        return new ResponseEntity<>("✅ API is running! Available endpoints: /products, /product/{id}, /product (POST), /products/{id}/image", HttpStatus.OK);
    }


    @GetMapping("/products")

    public ResponseEntity<List<Product>> getAllProduct() {
        return new ResponseEntity<>(service.getAllProduct(), HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable int id) {
        Product product = service.getProductByID(id);
        if (product != null)
            return new ResponseEntity<>(product, HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile) {
        try {
            Product product1 = service.addproduct(product, imageFile);
            return new ResponseEntity<>(product1, HttpStatus.CREATED);
        } catch (Exception E) {
            return new ResponseEntity<>(E.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getImageByProductID(@PathVariable int productId) {
        Product product = service.getProductByID(productId);
        byte[] imageFile = product.getImageDate();

        if (product.getImageType() == null) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(product.getImageType()))
                .body(imageFile);
    }

    @PutMapping("/product/{id}")
    public ResponseEntity<?> updateProduct(
            @PathVariable Long id,
            @RequestPart("product") Product product,
            @RequestPart(value = "imageFile", required = false) MultipartFile imageFile) throws IOException {

        Product updatedProduct = service.updateProduct(id, product, imageFile);

        if (updatedProduct != null) {
            return ResponseEntity.ok(updatedProduct);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
        }
    }



        @DeleteMapping("/product/{id}")
        public ResponseEntity<String> deleteproduct ( @PathVariable int id ){
            Product product = service.getProductByID(id);
            if (product != null) {
                service.deleteproduct(id);
                return new ResponseEntity<>("deleted", HttpStatus.OK);
            } else
                return new ResponseEntity<>("product not found ", HttpStatus.BAD_REQUEST);
        }
    }












