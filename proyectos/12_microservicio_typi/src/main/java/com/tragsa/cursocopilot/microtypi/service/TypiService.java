package com.tragsa.cursocopilot.microtypi.service;

import java.util.List;

import com.tragsa.cursocopilot.microtypi.dto.Comentario;
import com.tragsa.cursocopilot.microtypi.dto.Post;

public interface TypiService {
	List<Post> getPosts();
	List<Comentario> getCommentsByPost(Integer postId);
	void createPost(Post post);
}
