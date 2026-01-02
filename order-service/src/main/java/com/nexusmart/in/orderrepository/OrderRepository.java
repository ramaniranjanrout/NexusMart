package com.nexusmart.in.orderrepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nexusmart.in.orderentity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long>{

}
