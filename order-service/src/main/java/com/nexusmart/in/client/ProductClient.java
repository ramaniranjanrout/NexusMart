package com.nexusmart.in.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.nexusmart.in.dto.ProductResponse;

@FeignClient(name = "product-service", url = "http://localhost:8081/api/products")
public interface ProductClient {
    @GetMapping("/{id}")
    ProductResponse getProductById(@PathVariable("id") Long id);
}
