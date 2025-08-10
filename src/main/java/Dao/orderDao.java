package Dao;

import Model.Article;
import Model.ArticleEntity;
import Model.Order;
import Model.OrderEntity;
import Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

public class orderDao {

    @Autowired
    private OrderRepository orderRepository;

    public Order createOrder(Order order) {
        return toOrderList(orderRepository.save(toOrderEntity(order)));
    }

    private Order toOrderList(OrderEntity orderEntity) {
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
}
