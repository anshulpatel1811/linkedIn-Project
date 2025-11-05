package com.linkedin.post_service.service.impl;

import org.springframework.stereotype.Service;

import com.linkedin.post_service.entity.PostLike;
import com.linkedin.post_service.exception.BadRequestException;
import com.linkedin.post_service.exception.ResourceNotFoundException;
import com.linkedin.post_service.repository.PostLikeRepository;
import com.linkedin.post_service.repository.PostRepository;
import com.linkedin.post_service.service.PostLikeService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class PostLikeServiceImpl implements PostLikeService{

	private final PostLikeRepository postLikeRepository;
	private final PostRepository postRepository;

	@Override
	public void likePost(Long userId, Long postId) {
		log.info("Attempting to like the post with id : {}",postId);
		boolean exists = postRepository.existsById(postId);
		if(!exists) throw new ResourceNotFoundException("Post not found with id : "+postId);
		
		Boolean alreadyLiked = postLikeRepository.existsByUserIdAndPostId(userId, postId);
		if(alreadyLiked) throw new BadRequestException("Cannot like the same post again");
		
		PostLike postLike = new PostLike();
		postLike.setPostId(postId);
		postLike.setUserId(userId);
		postLikeRepository.save(postLike);
		log.info("Post with id : {} liked Successfully",postId);
	}

	@Override
	public void unlikePost(Long userId, Long postId) {
		log.info("Attempting to unlike the post with id : {}",postId);
		boolean exists = postRepository.existsById(postId);
		if(!exists) throw new ResourceNotFoundException("Post not found with id : "+postId);
		
		Boolean alreadyLiked = postLikeRepository.existsByUserIdAndPostId(userId, postId);
		if(!alreadyLiked) throw new BadRequestException("Cannot unlike the post which is not liked");
		
		postLikeRepository.deleteByUserIdAndPostId(userId, postId);
		log.info("Post with id : {} unliked Successfully",postId);
	}
	
	
}
