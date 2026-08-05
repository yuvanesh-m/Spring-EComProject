package com.yuva.SpringBootProject.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import com.yuva.SpringBootProject.model.Product;
import com.yuva.SpringBootProject.repo.ProductRepo;

@Service
public class ProductService {

	@Autowired
	private ProductRepo repo;
	
	public List<Product> getAllProducts() {
		
		return repo.findAll();
	}

	@Cacheable(value= "product" , key ="#prodId")
	public Product getProduct(int prodId) {
		
		return repo.findById(prodId).orElse(new Product());
	}
	
	public Product addProduct(@RequestPart Product product, 
							 @RequestPart MultipartFile imageFile) throws IOException {
		product.setImageName(imageFile.getOriginalFilename());
		product.setImageType(imageFile.getContentType());
		product.setImageData(imageFile.getBytes());
		
		return repo.save(product);
	}

	@CachePut(value="product" , key="#id")
	public Product updateProduct(int id, Product product, MultipartFile img) throws IOException {
		product.setImageName(img.getName());
		product.setImageType(img.getContentType());
		product.setImageData(img.getBytes());
		
		return repo.save(product);
	}

	@CacheEvict(value="product",key="#id")
	public Boolean deleteProduct(int id) {
		Product p = repo.findById(id).orElse(null);
		if(p==null)return false;
		repo.deleteById(id);
		return true;
	}

	public List<Product> searchProduct(String keyword) {
		return repo.searchProduct(keyword);
	}
	
	

	
	
}
