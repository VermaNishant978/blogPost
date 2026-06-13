package com.blogPost.blogPost.service;
import com.blogPost.blogPost.models.Author;
import org.springframework.stereotype.*;

import java.time.LocalDateTime;
import java.util.*;
import com.blogPost.blogPost.DAO.*;

@Component
@Service
public interface BlogService {
	
	public List<ArticleDAO> getListOfAllArticles();
	public List<ArticleDAO> getListOfAllArticlesByPublishingDate(LocalDateTime date);
	public ArticleDAO getArticleById(Integer id);
	public void createArticle(ArticleDAO article);
	public void deleteArticleById(Integer id);
	public void updateArticleById(Integer id);
	public void createAuthor(AuthorDAO author);
	public List<AuthorDAO> getAuthorList();
}
