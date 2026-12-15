package com.tragsa.cursocopilot.microtypi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tragsa.cursocopilot.microtypi.dto.Comentario;
import com.tragsa.cursocopilot.microtypi.dto.Post;
import com.tragsa.cursocopilot.microtypi.service.TypiService;

@RestController
@RequestMapping("/api/typi")
public class TypiController {

	private final TypiService service;

	public TypiController(TypiService service) {
		this.service = service;
	}

	@GetMapping("/posts")
	public ResponseEntity<List<Post>> getPosts() {
		return ResponseEntity.ok(service.getPosts());
	}

	@GetMapping("/posts/{postId}/comments")
	public ResponseEntity<List<Comentario>> getCommentsByPost(@PathVariable Integer postId) {
		return ResponseEntity.ok(service.getCommentsByPost(postId));
	}

	@PostMapping("/posts")
	public ResponseEntity<Void> createPost(@RequestBody Post post) {
		service.createPost(post);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}
}