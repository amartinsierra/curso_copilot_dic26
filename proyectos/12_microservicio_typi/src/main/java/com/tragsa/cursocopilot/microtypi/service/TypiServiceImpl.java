package com.tragsa.cursocopilot.microtypi.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

import com.tragsa.cursocopilot.microtypi.dto.Comentario;
import com.tragsa.cursocopilot.microtypi.dto.Post;
@Service
public class TypiServiceImpl implements TypiService {
	private final String URL_BASE = "https://jsonplaceholder.typicode.com";
	private final RestClient restClient;

	public TypiServiceImpl(RestClient restClient) {
		this.restClient = restClient;
	}

	@Override
	public List<Post> getPosts() {
		Post[] posts = restClient.get()
				.uri(URL_BASE + "/posts")
				.retrieve()
				.body(Post[].class);

		return posts == null ? List.of() : Arrays.asList(posts);
	}

	@Override
	public List<Comentario> getCommentsByPost(Integer postId) {
		Comentario[] comentarios = restClient.get()
				.uri(URL_BASE + "/comments?postId=" + postId)
				.retrieve()
				.body(Comentario[].class);

		return comentarios == null ? List.of() : Arrays.asList(comentarios);
	}

	@Override
	public void createPost(Post post) {
		restClient.post()
				.uri(URL_BASE + "/posts")
				.contentType(MediaType.APPLICATION_JSON)
				.body(post)
				.retrieve()
				.toBodilessEntity();
	}

}
