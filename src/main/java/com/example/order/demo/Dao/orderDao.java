package com.example.order.demo.Dao;

import com.example.order.demo.Model.Article;
import com.example.order.demo.Model.ArticleEntity;
import com.example.order.demo.Model.Order;
import com.example.order.demo.Model.OrderEntity;
import com.example.order.demo.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class orderDao {

    @Autowired
    private OrderRepository orderRepository;

    public Order createOrder(Order order) {
        return toOrder(orderRepository.save(toOrderEntity(order)));
    }

    private Order toOrder(OrderEntity orderEntity) {
        Order order = new Order();
        order.setArticleList(toArticleList(orderEntity.getArticleEntityList()));
        order.setId(orderEntity.getId());
        return order;
    }

    private OrderEntity toOrderEntity(Order order) {
        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setArticleEntityList(toArticleEntity(order.getArticleList()));
        orderEntity.setId(order.getId());
        return orderEntity;
    }

    private List<Article> toArticleList(List<ArticleEntity> articleEntities) {
        List<Article> articleList = new ArrayList<>();
        for (ArticleEntity entity: articleEntities){
            Article article = new Article();
            article.setId(entity.getId());
            article.setPrice(entity.getPrice());
            article.setTitle(entity.getTitle());
            articleList.add(article);
        }
        return articleList;
    }

    private List<ArticleEntity> toArticleEntity(List<Article> articleList) {
        List<ArticleEntity> articleEntityList = new ArrayList<>();
        for (Article article: articleList){
            ArticleEntity entity = new ArticleEntity();
            entity.setId(article.getId());
            entity.setPrice(article.getPrice());
            entity.setTitle(article.getTitle());
            articleEntityList.add(entity);
        }
        return articleEntityList;
    }

    public List<Order> getAllOrders() {
        return toOrderList(orderRepository.findAll());
    }

    private List<Order> toOrderList(List<OrderEntity> allOrders) {
        List<Order> orderList = new ArrayList<>();
        for (OrderEntity orderEntity: allOrders){
            orderList.add(toOrder(orderEntity));
        }
        return orderList;
    }
}
