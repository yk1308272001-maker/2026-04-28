package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

@Component
@SessionScope
public class Cart {
	private List<Item> carts = new ArrayList<>();

	public List<Item> getCarts() {
		return carts;
	}

}
