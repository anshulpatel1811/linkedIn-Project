package com.linkedin.post_service.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.linkedin.post_service.dto.PostCreateRequestDto;
import com.linkedin.post_service.dto.PostDto;
import com.linkedin.post_service.entity.Post;
import com.linkedin.post_service.exception.ResourceNotFoundException;
import com.linkedin.post_service.repository.PostRepository;
import com.linkedin.post_service.service.PostService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class PostServiceImpl implements PostService{

	private final PostRepository postRepository;
	private final ModelMapper modelMapper;
	
	@Override
	public PostDto createPost(PostCreateRequestDto requestDto,Long userId) {
		
		Post post = modelMapper.map(requestDto, Post.class);
		post.setUserId(userId);
		Post savePost = postRepository.save(post);
		return modelMapper.map(savePost, PostDto.class);
	}

	@Override
	public PostDto getPostById(Long postId) {
		Post post = postRepository.findById(postId).orElseThrow(()->new ResourceNotFoundException("Post not found with id : "+postId));
		return modelMapper.map(post, PostDto.class);
	}

	@Override
	public List<PostDto> getAllPotsOfUser(Long userId) {
		List<Post> posts = postRepository.findByUserId(userId);
		
		return posts
				.stream()
				.map((element)->modelMapper.map(element, PostDto.class))
				.collect(Collectors.toList());
	}

}
