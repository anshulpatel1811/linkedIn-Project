package com.linkedin.post_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.linkedin.post_service.dto.PostCreateRequestDto;
import com.linkedin.post_service.dto.PostDto;
import com.linkedin.post_service.service.PostService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/core")
public class PostsController {

	private final PostService postService;
	
	@PostMapping
	public ResponseEntity<PostDto> createPost(@RequestBody PostCreateRequestDto request, HttpServletRequest httpServletRequest){
		
		PostDto postDto = postService.createPost(request, 1l);
		return new ResponseEntity<PostDto>(postDto, HttpStatus.CREATED);
	}
	
	@GetMapping("/{postId}")
	public ResponseEntity<PostDto> getPost(@PathVariable Long postId){
		PostDto postDto = postService.getPostById(postId);
		return new ResponseEntity<PostDto>(postDto, HttpStatus.OK);
	}
	
	@GetMapping("/users/{userId}/allPosts")
	public ResponseEntity<List<PostDto>> getAllPostsOfUser(@PathVariable Long userId){
		List<PostDto> allPotsOfUser = postService.getAllPotsOfUser(userId);
		return new ResponseEntity<>(allPotsOfUser, HttpStatus.OK);
	}
}
