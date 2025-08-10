package Service;

import Model.Article;
import Model.Order;
import Dao.orderDao;

@org.springframework.stereotype.Service
public class OrderService {
    private orderDao orderDao;

    public Order createOrder(Order order) {
        int countProduct = 0;
        for (Article articleList: order.getArticleList()){
            if (articleList.getId() == null || articleList.getId().equals("")){
                return null;
            }
        }
        return orderDao.createOrder(order);
    }
}
