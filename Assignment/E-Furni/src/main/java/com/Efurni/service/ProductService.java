package com.Efurni.service;

	import com.Efurni.model.Product;
	import com.Efurni.Repository.ProductRepository;
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;

	import java.util.List;
	import java.util.Optional;

	@Service
	public class ProductService {
	    
	    @Autowired
	    private ProductRepository productRepository;
	    
	    // Get all products
	    public List<Product> getAllProducts() {
	        return productRepository.findAll();
	    }
	    
	    // Get product by ID
	    public Optional<Product> getProductById(Long id) {
	        return productRepository.findById(id);
	    }
	    
	    // Get products by category
	    public List<Product> getProductsByCategory(String category) {
	        return productRepository.findByCategory(category);
	    }
	    
	    // Get products by brand
	    public List<Product> getProductsByBrand(String brand) {
	        return productRepository.findByBrand(brand);
	    }
	    
	    // Search products by name
	    public List<Product> searchProducts(String query) {
	        return productRepository.findByNameContainingIgnoreCase(query);
	    }
	    
	    // Create new product
	    public Product createProduct(Product product) {
	        return productRepository.save(product);
	    }
	    
	    // Update product
	    public Product updateProduct(Long id, Product productDetails) {
	        Product product = productRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
	        
	        product.setName(productDetails.getName());
	        product.setCategory(productDetails.getCategory());
	        product.setBrand(productDetails.getBrand());
	        product.setPrice(productDetails.getPrice());
	        product.setDescription(productDetails.getDescription());
	        product.setStockQuantity(productDetails.getStockQuantity());
	        product.setImageUrl(productDetails.getImageUrl());
	        product.setSpecifications(productDetails.getSpecifications());
	        
	        return productRepository.save(product);
	    }
	    
	    // Delete product
	    public void deleteProduct(Long id) {
	        Product product = productRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
	        productRepository.delete(product);
	    }
}
