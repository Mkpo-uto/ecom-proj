package com.mkpoutoe.service;

import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.mkpoutoe.model.Product;
import com.mkpoutoe.repo.ProductRepo;

@Service
public class ProductService {
	
	private ProductRepo repo;
	
	public ProductService(ProductRepo repo) {
		super();
		this.repo = repo;
	}


	public List<Product> getAllProducts() {
		
		return repo.findAll();
	}


	public Product getProductById(int id) {
		return repo.findById(id).orElse(null);
	}


	public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
		product.setImageName(imageFile.getOriginalFilename());
		product.setImageType(imageFile.getContentType());
		product.setImageData(imageFile.getBytes());
		return repo.save(product);
	}

}
