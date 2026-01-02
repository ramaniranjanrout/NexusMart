package com.nexusmart.in.ordercontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nexusmart.in.client.ProductClient;
import com.nexusmart.in.dto.ProductResponse;
import com.nexusmart.in.orderentity.Order;
import com.nexusmart.in.orderrepository.OrderRepository;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderRepository repository;

    @Autowired
    private ProductClient productClient;

    @PostMapping("/placeOrder")
    public String placeOrder(@RequestBody Order order) {
        ProductResponse product = productClient.getProductById(order.getProductId());
        order.setTotalPrice(product.getPrice() * order.getQuantity());
        repository.save(order);
        return "Order Placed Successfully! Total Price: " + order.getTotalPrice();
    }

}
