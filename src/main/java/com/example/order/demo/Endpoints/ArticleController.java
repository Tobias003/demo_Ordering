package com.example.order.demo.Endpoints;

import com.example.order.demo.Model.Article;
import com.example.order.demo.Service.ArticleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @PostMapping("/create/Article")
    public Article createArticle(Article article){
        return articleService.addArticle(article);
    }

    @GetMapping("/get/Articles")
    public List<Article> getAllArticle(){
        return articleService.getAllArticles();
    }

    @PatchMapping("/change/Article/{id}")
    public Article changeArticleById(@RequestParam String id, @RequestBody Article article){
        return articleService.changeArticleById(id, article);
    }

}