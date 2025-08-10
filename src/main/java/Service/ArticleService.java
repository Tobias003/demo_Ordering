package Service;

import Dao.ArticleDao;
import Model.Article;

public class ArticleService {

    private ArticleDao articleDao;

    public Article addArticle(Article article) {
        if (article.getPrice().isBlank() || article.getPrice().isEmpty()){
            return null;
        }
        if(article.getTitle().isBlank() || article.getTitle().isEmpty()){
            return null;
        }
        return articleDao.addArticle(article);
    }
}
