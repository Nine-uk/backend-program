package me.gdu.springdeveloper.controller;

import lombok.RequiredArgsConstructor;
import me.gdu.springdeveloper.dao.Article;
import me.gdu.springdeveloper.dto.ArticleResponse;
import me.gdu.springdeveloper.dto.ArticleViewResponse;
import me.gdu.springdeveloper.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class BlogViewController {

    private final BlogService blogService;

    @GetMapping("/articles")
    public String getArticles(Model model){
        List<Article> articles = blogService.findAll();
        List<ArticleViewResponse> result = articles.stream().map(ArticleViewResponse::new).toList();
        model.addAttribute("articles", result);
        return "articleList";
    }

    @GetMapping("/articles/{id}")
    public String getArticle(@PathVariable Long id, Model model){
        // id에 해당 블로그 글 가져오기.
        Article article = blogService.findById(id);
        model.addAttribute("article", new ArticleViewResponse(article));
        return "articleView";
    }
    @GetMapping("/new-article")
    public String newArticle(@RequestParam(required = false) Long id, Model model){
        if (id == null) {   // 새로운 블로그 글 등록 요청
            model.addAttribute("article", new ArticleViewResponse());
        } else { // 기존 글 변경하기 위한 페이지 요청
            Article article = blogService.findById(id);
            model.addAttribute("article", new ArticleViewResponse(article));
        }
        return "newArticle";
    }
}
