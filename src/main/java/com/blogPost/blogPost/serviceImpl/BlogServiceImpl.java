package com.blogPost.blogPost.serviceImpl;

import com.blogPost.blogPost.DAO.AuthorDAO;
import com.blogPost.blogPost.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.List;

import com.blogPost.blogPost.DAO.ArticleDAO;
import com.blogPost.blogPost.models.*;
import com.blogPost.blogPost.service.BlogService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BlogServiceImpl implements BlogService {

	@Autowired
	BlogRepository blogRepository;

	@Autowired
	AuthorRepository authorRepository;

	@Override
	public List<ArticleDAO> getListOfAllArticles() {
		// TODO Auto-generated method stub
		List<Article> articleList = blogRepository.findAll();
		
		List<ArticleDAO> articleDAOList = new ArrayList<>();
		for (Article article : articleList)
		{
			articleDAOList.add(copyToArticleDAO(article));
		}
		return articleDAOList;
	}

	@Override
	public List<ArticleDAO> getListOfAllArticlesByPublishingDate(LocalDateTime date) {
		// TODO Auto-generated method stub
		List<Article> articleList = blogRepository.findByPublishingDate(date);
		List<ArticleDAO> articleListDao = new ArrayList<>();
		for (Article article : articleList) {
			articleListDao.add(copyToArticleDAO(article));
		}
		return articleListDao;
	}

	@Override
	public ArticleDAO getArticleById(Integer Id) {
		// TODO Auto-generated method stub
		Article article = blogRepository.findById(Id).orElse(null);
        if (article == null)
			return null;
        return (copyToArticleDAO(article));
	}

	@Override
	public void createArticle(ArticleDAO articleDao) {
		// TODO Auto-generated method stub
		Author author = authorRepository.findById(articleDao.getAuthorId()).orElseThrow();
		Article article = copyDAOToArticle(articleDao,author);
		blogRepository.save(article);
	}

	@Override
	public void deleteArticleById(Integer id) {
		// TODO Auto-generated method stub
		if(blogRepository.existsById(id))
			blogRepository.deleteById(id);
	}

	@Override
	public void updateArticleById(Integer id) {
		// TODO Auto-generated method stub

	}

	@Override
	public void createAuthor(AuthorDAO authordao) {

		authorRepository.save(copyToAuthor(authordao));
	}

	@Override
	public List<AuthorDAO> getAuthorList() {
		List<Author> authorList = authorRepository.findAll();
		List<AuthorDAO> authorDAOList = new ArrayList<>();
		for (Author author : authorList)
		{
			authorDAOList.add(copyAuthorDAOToAuthor(author));
		}
		return authorDAOList;
	}

	public ArticleDAO copyToArticleDAO(Article article) {
		ArticleDAO articleDao = new ArticleDAO();
		articleDao.setId(article.getId());
		articleDao.setTopic(article.getTopic());
		articleDao.setTag(article.getTag());
		articleDao.setAuthorId(article.getAuthor().getAuthorId());
		articleDao.setPublishingDate(article.getPublishingDate());
		return articleDao;
	}
	public Article copyDAOToArticle(ArticleDAO articleDAO, Author author) {
		Article article = new Article();
		article.setAuthor(author);
		article.setTag(articleDAO.getTag());
		article.setTopic(articleDAO.getTopic());
		article.setPublishingDate(articleDAO.getPublishingDate());
		return article;
	}
	public Author copyToAuthor(AuthorDAO authordao)
	{
		Author author = new Author();
		author.setAuthorAddress(authordao.getAuthorAddress());
		author.setAuthorName(authordao.getAuthorName());
		author.setAuthorPhoneNumber(authordao.getAuthorPhoneNumber());
		return author;
	}
	public AuthorDAO copyAuthorDAOToAuthor(Author author)
	{
		AuthorDAO authordao = new AuthorDAO();
		authordao.setAuthorAddress(author.getAuthorName());
		authordao.setAuthorId(author.getAuthorId());
		authordao.setAuthorPhoneNumber(author.getAuthorPhoneNumber());
		authordao.setAuthorName(author.getAuthorName());
		return authordao;
	}
}
