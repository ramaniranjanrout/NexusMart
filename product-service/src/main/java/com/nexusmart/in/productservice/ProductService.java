package com.nexusmart.in.productservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.nexusmart.in.productentity.Product;
import com.nexusmart.in.productrepository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    //Add(Create)
    public Product addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        return repository.save(product);
    }

    //Get (Read)
    public Object getProduct(Long id) {
        if (id == null) {
            return "Product ID cannot be null!";
        }
        Product product = repository.findById(id).orElse(null);
        if (product == null) {
            return "Product ID not found!";
        }
        if (product.isDeleted()) {
            return "This product has been removed.";
        }
        return product;
    }

    //Update 
    public Object updateProduct(Long id, Product newProductData) {
        if (id == null) {
            return "Product ID cannot be null!";
        }
        Product existingProduct = repository.findById(id).orElse(null);
        if (existingProduct == null || existingProduct.isDeleted()) {
            return "Product not found or has been deleted!";
        }
        existingProduct.setProduct_name(newProductData.getProduct_name());
        existingProduct.setDescription(newProductData.getDescription());
        existingProduct.setPrice(newProductData.getPrice());
        existingProduct.setStock(newProductData.getStock());
        return repository.save(existingProduct);
    }

    // Delete
    public String deleteProduct(Long id) {
        if (id == null) {
            return "Product ID cannot be null!";
        }
        Product product = repository.findById(id).orElse(null);
        if (product != null) {
            product.setDeleted(true);
            repository.save(product);
            return "Product Removed Successfully (Soft Delete)";
        }
        return "Product not found!";
    }
}
