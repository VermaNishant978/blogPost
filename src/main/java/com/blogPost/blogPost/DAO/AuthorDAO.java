package com.blogPost.blogPost.DAO;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.*;
import org.springframework.stereotype.Component;

@Setter
@Getter
@Component
@NoArgsConstructor
@AllArgsConstructor
public class AuthorDAO {

	private Integer authorId;
	private String authorName;
	private String authorAddress;	
	private int authorPhoneNumber;
}
