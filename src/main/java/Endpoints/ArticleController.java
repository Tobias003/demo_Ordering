package Endpoints;

import Model.Article;
import Model.Order;
import Service.ArticleService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ArticleController {

    private ArticleService articleService;

    @PostMapping("/create/Article")
    public Article createOrder(Article article){
        return articleService.addArticle(article);
    }

}