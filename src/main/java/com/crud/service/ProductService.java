package com.crud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import com.crud.dao.ProductDao;
import com.crud.entity.Product;
import com.crud.entity.User;
import com.crud.repository.UserRepo;

@Service
public class ProductService {
	
	@Autowired
	private ProductDao pd;
	
	@Autowired
	private UserRepo userRepo;
	
	public List<Product> getAllProducts(){
		return pd.getAllProduct();
	}
	
	public Product createProduct(Product product, String userEmail) {
		User user = userRepo.findByUserEmail(userEmail)
				.orElseThrow(() -> new UsernameNotFoundException("User Not Found with email: " + userEmail));
		product.setUser(user);
		return pd.createProduct(product);
	}
	
	public Product getProductById(String id) {
		return pd.getProductById(id);
	}
	
	public Product updateProduct(String id, Product updatedProduct) {
		return pd.updateProduct(id, updatedProduct);
	}
	
	public void deleteProduct(String id) {
		pd.deleteProduct(id);
	}

}
