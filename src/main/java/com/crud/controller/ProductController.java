package com.crud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.security.core.Authentication;

import com.crud.entity.Product;
import com.crud.service.ProductService;

@RestController
public class ProductController {
	
	
	
	@Autowired
	private ProductService ps;
	
	@GetMapping("/all-products")
	public List<Product> getAllProducts(){
		return ps.getAllProducts();
	}
	
	@GetMapping("/get-product/{id}")
	public Product getProductById(@PathVariable("id") String id) {
		return ps.getProductById(id);
	}
	
	@PostMapping("/create-product")
	public Product createProduct(@RequestBody Product product, Authentication authentication) {
		String userEmail = authentication.getName();
		return ps.createProduct(product, userEmail);
	}
	
	@PutMapping("/update-product/{id}")
	public Product updateProduct(@PathVariable("id") String id, @RequestBody Product product) {
		return ps.updateProduct(id, product);
	}
	
	@DeleteMapping("/delete-product/{id}")
	public void deleteProduct(@PathVariable("id") String id) {
		ps.deleteProduct(id);
	}
	
}
