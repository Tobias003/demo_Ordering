package Dao;

import Model.Article;
import Model.ArticleEntity;
import Repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;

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


}
