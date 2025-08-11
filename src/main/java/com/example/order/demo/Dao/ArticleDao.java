package com.example.order.demo.Dao;

import com.example.order.demo.Model.Article;
import com.example.order.demo.Model.ArticleEntity;
import com.example.order.demo.Repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class ArticleDao {

    @Autowired
    private ArticleRepository articleRepository;

    public Article addArticle(Article article) {
        return toArticle(articleRepository.save(toArticleEntity(article)));
    }

    private Article toArticle(ArticleEntity articleEntity) {
        Article article = new Article();
        article.setTitle(articleEntity.getTitle());
        article.setPrice(articleEntity.getPrice());
        article.setId(articleEntity.getId());
        return article;
    }

    private ArticleEntity toArticleEntity(Article article) {
        ArticleEntity articleEntity = new ArticleEntity();
        articleEntity.setTitle(article.getTitle());
        articleEntity.setPrice(article.getPrice());
        articleEntity.setId(article.getId());
        return articleEntity;
    }


    public List<Article> getAllArticles() {
        return articleToList(articleRepository.findAll());
    }

    private List<Article> articleToList(List<ArticleEntity> articleList){
        List<Article> articles = new ArrayList<>();
        for (ArticleEntity articleEntity: articleList){
            articles.add(toArticle(articleEntity));
        }
        return articles;
    }

    public Article getArticleById(String id) {
        return toArticle(articleRepository.getReferenceById(Integer.valueOf(id)));
    }

    public Article changeArticle(Article article) {
        return toArticle(articleRepository.save(toArticleEntity(article)));
    }
}
