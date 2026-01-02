package com.nexusmart.in.productrepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nexusmart.in.productentity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{

}
