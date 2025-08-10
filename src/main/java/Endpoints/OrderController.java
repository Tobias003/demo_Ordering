package Endpoints;

import Model.Order;
import Service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    private OrderService orderService;

    @PostMapping("/create/order")
    public Order createOrder(Order order){
        return orderService.createOrder(order);
    }

}