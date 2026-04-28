package com.example.demo.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Account;
import com.example.demo.model.Cart;
import com.example.demo.model.Item;

@Controller
public class CartController {

	private final HttpSession session;
	private final Cart cart;
	private final Account account;

	public CartController(HttpSession session, Cart cart, Account account) {
		this.session = session;
		this.cart = cart;
		this.account = account;
	}

	@GetMapping({ "/cart/", "/cart/logout" })
	public String index() {
		session.invalidate();
		return "cartLogin";
	}

	@GetMapping("/cart")
	public String showCart() {
		return "cart";
	}

	@PostMapping("/cart/add")
	public String addCart(
			@RequestParam String name,
			@RequestParam Integer price) {
		cart.getCarts().add(new Item(name, price));
		return "cart";
	}

	@GetMapping("/cart/clear")
	public String clearCart() {
		cart.getCarts().clear();
		return "cart";
	}

	@PostMapping("/cart/login")
	public String login(
			@RequestParam String name) {
		account.setName(name);
		return "cart";
	}
}
