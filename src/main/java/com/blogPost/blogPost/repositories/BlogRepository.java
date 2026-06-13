package com.blogPost.blogPost.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.blogPost.blogPost.models.*;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Repository
@Component
public interface BlogRepository extends JpaRepository<Article, Integer> {

    List<Article> findByPublishingDate(LocalDateTime date);
}
