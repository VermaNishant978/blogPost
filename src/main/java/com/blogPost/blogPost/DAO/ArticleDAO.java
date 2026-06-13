package com.blogPost.blogPost.DAO;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.blogPost.blogPost.models.Author;

import lombok.*;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ArticleDAO {

	private Integer id;
	private String topic;	
	private LocalDateTime publishingDate;
	private String tag;
	private Integer authorId;
}
