package com.blogPost.blogPost.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.*;
import org.springframework.stereotype.Component;

@Component
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class Article {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String topic;	
	private LocalDateTime publishingDate;
	private String tag;
	
	@ManyToOne(fetch = FetchType.LAZY) 
	@JoinColumn(name = "authorId", nullable = false)
	private Author author;
}
