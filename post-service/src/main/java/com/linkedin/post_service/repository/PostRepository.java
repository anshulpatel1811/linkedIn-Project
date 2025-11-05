package com.linkedin.post_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.linkedin.post_service.entity.Post;

public interface PostRepository extends JpaRepository<Post, Long>{
	List<Post> findByUserId(Long userId);
}
