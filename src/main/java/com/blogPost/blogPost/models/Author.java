package com.blogPost.blogPost.models;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;
import lombok.*;

@Component
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Author {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer authorId;
	private String authorName;
	private String authorAddress;	
	private int authorPhoneNumber;
}
