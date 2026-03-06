package com.Efurni.Repository;

	import com.Efurni.model.Product;
	import org.springframework.data.jpa.repository.JpaRepository;
	import org.springframework.stereotype.Repository;

	import java.util.List;

	@Repository
	public interface ProductRepository extends JpaRepository<Product, Long> {
	    
	    // Find products by category
	    List<Product> findByCategory(String category);
	    
	    // Find products by brand
	    List<Product> findByBrand(String brand);
	    
	    // Find products by name containing (search functionality)
	    List<Product> findByNameContainingIgnoreCase(String name);
	    
	    // Find products by category and brand
	    List<Product> findByCategoryAndBrand(String category, String brand);
}
