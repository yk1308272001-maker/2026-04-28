package com.example.demo.controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Account;
import com.example.demo.model.Post;
import com.example.demo.model.PostList;

@Controller
public class BlogController {

	private final HttpSession session;
	private final Account account;
	private final PostList postList;

	public BlogController(
			HttpSession session,
			Account account,
			PostList postList) {
		this.session = session;
		this.account = account;
		this.postList = postList;
	}

	@GetMapping({ "/", "/logout" })
	public String index() {
		session.invalidate();
		return "login";
	}

	@PostMapping("/login")
	public String login(
			@RequestParam String name,
			Model model) {
		account.setName(name);
		model.addAttribute("error", "first");

		return "blog";
	}

	@PostMapping("/blog")
	public String posts(
			@RequestParam String title,
			@RequestParam String mood,
			@RequestParam String content,
			Model model) {
		List<Post> allPosts = postList.getPosts();
		if (title.equals("")) {
			model.addAttribute("error", "error");
		} else {
			allPosts.add(new Post(title, mood, content));
		}

		return "blog";
	}

}
