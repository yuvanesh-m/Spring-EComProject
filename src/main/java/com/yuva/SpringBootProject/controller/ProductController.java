package com.yuva.SpringBootProject.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.yuva.SpringBootProject.model.Product;
import com.yuva.SpringBootProject.service.ProductService;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {
	
	@Autowired
	private ProductService service;
	
	@GetMapping("/")
	public String greet() {
		return "hello world";
	}
	
	@GetMapping("/products")
	public List<Product> getAllProducts(){
		return service.getAllProducts();
	}
	
	@GetMapping("/product/{prodId}")
	public Product getProduct(@PathVariable int prodId) {
		return service.getProduct(prodId);
	}
	
	@PostMapping("/product")
	public ResponseEntity<?> addProduct(@RequestPart Product product , 
										@RequestPart MultipartFile imageFile){
		
		try {
			Product p = service.addProduct(product,imageFile);
			return new ResponseEntity<>(p,HttpStatus.ACCEPTED);
		}
		catch(Exception e) {
			return new ResponseEntity<>(HttpStatus.NOT_ACCEPTABLE);
		}
		
	}
	
	@GetMapping("/product/{productId}/image")
	public ResponseEntity<byte[]> getImageByPoductId(@PathVariable int productId){
		try{
			Product product= service.getProduct(productId);
			byte[] imageFile = product.getImageData();
			return ResponseEntity.ok()
					.contentType(MediaType.valueOf(product.getImageType()))
					.body(imageFile);
		
		}
		catch(Exception e) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
	
	@PutMapping("/product/{id}")
	public ResponseEntity<String> updateProduct(@PathVariable int id,
												@RequestPart Product product,
												@RequestPart MultipartFile imageFile){
		Product p= null;
		try {
			p = service.updateProduct(id,product,imageFile);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(p!=null) {
			return new ResponseEntity<>("Product updated" , HttpStatus.OK);
		}
		
		return new ResponseEntity<>("Updation Failed" , HttpStatus.BAD_REQUEST);
	}
	
	@DeleteMapping("/product/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable int id){
		boolean p = service.deleteProduct(id);
		if(p) {
			return new ResponseEntity<>("Product Deleted" , HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>("Deletion Failed" , HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping("/products/search")
	public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword){
		System.out.println(keyword);
		List<Product>  p = service.searchProduct(keyword);
		if(p.size()>0) {
			return new ResponseEntity<>(p,HttpStatus.ACCEPTED);
		}
		return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
	}

}
