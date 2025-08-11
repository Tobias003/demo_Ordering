package com.example.order.demo.Service;

import com.example.order.demo.Dao.orderDao;
import com.example.order.demo.Model.Article;
import com.example.order.demo.Model.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private orderDao orderDao;

    @Autowired
    public OrderService(orderDao orderDao) {
        this.orderDao = orderDao;
    }

    public Order createOrder(Order order) {
        int countProduct = 0;
        for (Article articleList: order.getArticleList()){
            if (articleList.getId() == null || articleList.getId().equals("")){
                return null;
            }
        }
        return orderDao.createOrder(order);
    }

    public List<Order> getAllOrders() {
        return orderDao.getAllOrders();
    }
}
