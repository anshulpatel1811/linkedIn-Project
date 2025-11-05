package com.linkedin.post_service.service;

public interface PostLikeService {

	void likePost(Long userId,Long postId);
	void unlikePost(Long userId,Long postId);
}
