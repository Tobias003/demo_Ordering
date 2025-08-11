package com.example.order.demo.Model;

import java.util.List;
import java.util.UUID;

public class Order {

    private UUID id;
    private List<Article> articleList;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public List<Article> getArticleList() {
        return articleList;
    }

    public void setArticleList(List<Article> articleList) {
        this.articleList = articleList;
    }
}