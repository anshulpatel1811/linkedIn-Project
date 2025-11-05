package com.linkedin.post_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.linkedin.post_service.entity.PostLike;

import jakarta.transaction.Transactional;

public interface PostLikeRepository extends JpaRepository<PostLike, Long>{

	Boolean existsByUserIdAndPostId(Long userId,Long postId);
	
	@Transactional
	void deleteByUserIdAndPostId(Long userId,Long postId);
}
