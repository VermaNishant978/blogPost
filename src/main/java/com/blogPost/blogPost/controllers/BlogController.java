package com.blogPost.blogPost.controllers;

import com.blogPost.blogPost.DAO.ArticleDAO;
import com.blogPost.blogPost.DAO.AuthorDAO;
import com.blogPost.blogPost.models.Author;
import com.blogPost.blogPost.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/v1")
public class BlogController {

    @Autowired
    ArticleDAO articleDAO;

    @Autowired
    BlogService blogService;
    @Autowired
    private Author author;

    @GetMapping("/article/{Id}")
    public ArticleDAO getArticleById(@PathVariable Integer Id)
    {

        return (blogService.getArticleById(Id));
    }

    @PostMapping("/article/")
    public void createArticle(@RequestBody ArticleDAO articledao)
    {

        blogService.createArticle(articledao);
    }

    @PutMapping("/article/delete/{id}")
    public void deleteArticleById(@PathVariable Integer id)
    {
        blogService.deleteArticleById(id);
    }

    @PostMapping("/author/")
    public void createAuthor(@RequestBody AuthorDAO authorDao)
    {

        blogService.createAuthor(authorDao);
    }

    @GetMapping ("/article/all")
    public List<ArticleDAO> getListOfArticles()
    {
        return blogService.getListOfAllArticles();
    }

    @GetMapping("/article/search")
    public List<ArticleDAO> getArticlesByDate(@RequestParam LocalDateTime publishingdate)
    {
        return blogService.getListOfAllArticlesByPublishingDate(publishingdate);
    }


    @GetMapping("/author/")
    public List<AuthorDAO> getAuthorList()
    {
        return blogService.getAuthorList();
    }
}
