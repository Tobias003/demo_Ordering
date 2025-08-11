package com.example.order.demo.Service;

import com.example.order.demo.Dao.ArticleDao;
import com.example.order.demo.Model.Article;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ArticleService {

    private ArticleDao articleDao;

    @Autowired
    public ArticleService(ArticleDao articleDao) {
        this.articleDao = articleDao;
    }

    public Article addArticle(Article article) {
        if (article.getPrice().isBlank() || article.getPrice().isEmpty()){
            return null;
        }
        if(article.getTitle().isBlank() || article.getTitle().isEmpty()){
            return null;
        }
        return articleDao.addArticle(article);
    }

    public List<Article> getAllArticles() {
        return articleDao.getAllArticles();
    }

    public Article changeArticleById(String id, Article article) {
        Article originalArticle = articleDao.getArticleById(id);
        article.setId(originalArticle.getId());
        if (article.getPrice().isEmpty()){
            article.setPrice(originalArticle.getPrice());
        }
        if (article.getTitle().isEmpty()){
            article.setTitle(originalArticle.getTitle());
        }
        return articleDao.changeArticle(article);
    }
}
