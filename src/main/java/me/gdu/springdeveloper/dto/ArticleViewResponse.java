package me.gdu.springdeveloper.dto;

import lombok.Getter;
import me.gdu.springdeveloper.dao.Article;

@Getter
public class ArticleViewResponse {
    private Long id;
    private String title;
    private String content;

    public ArticleViewResponse(Article article){
        this.id = article.getId();
        this.title = article.getTitle();
        this.content = article.getContent();
    }
}
