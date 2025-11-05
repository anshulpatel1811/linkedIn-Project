package com.linkedin.post_service.service;

import java.util.List;

import com.linkedin.post_service.dto.PostCreateRequestDto;
import com.linkedin.post_service.dto.PostDto;

public interface PostService {

	PostDto createPost(PostCreateRequestDto requestDto,Long userId);
	
	PostDto getPostById(Long postId);
	
	List<PostDto> getAllPotsOfUser(Long userId);
}
