package com.example.order.demo.Endpoints;

import com.example.order.demo.Model.Order;
import com.example.order.demo.Service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/create/order")
    public Order createOrder(Order order){
        return orderService.createOrder(order);
    }

    @GetMapping("/get/Orders")
    public List<Order> getAllOrders(){
        return orderService.getAllOrders();
    }
}