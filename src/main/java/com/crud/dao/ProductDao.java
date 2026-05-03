package com.crud.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.crud.entity.Product;
import com.crud.repository.ProductRepo;

@Repository
public class ProductDao {
	
	@Autowired
	private ProductRepo pr;
	
	public List<Product> getAllProduct() {
		return pr.findAll();
	}
	
	public Product createProduct(Product product) {
		return pr.save(product);
	}
	
	public Product getProductById(String id) {
		return pr.findById(id).orElse(null);
	}
	
	public Product updateProduct(String id, Product updatedProduct) {
		return pr.findById(id)
				.map(product -> {
					product.setProductName(updatedProduct.getProductName());
					product.setProductPrice(updatedProduct.getProductPrice());
					return pr.save(product);
				}).orElse(null);
	}
	
	public void deleteProduct(String id) {
		pr.deleteById(id);
	}
}
