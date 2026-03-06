package com.Efurni.model;

	import jakarta.persistence.*;
	@Entity
	@Table(name = "products")
	public class Product {
	    
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    
	    @Column(nullable = false)
	    private String name;
	    
	    @Column(nullable = false)
	    private String category;
	    
	    @Column(nullable = false)
	    private String brand;
	    
	    @Column(nullable = false)
	    private Double price;
	    
	    @Column(length = 1000)
	    private String description;
	    
	    @Column(name = "stock_quantity")
	    private Integer stockQuantity;
	    
	    @Column(name = "image_url")
	    private String imageUrl;
	    
	    @Column(length = 1000)
	    private String specifications;
	    
	    // Default Constructor
	    public Product() {
	    }
	    
	    // Constructor with all fields
	    public Product(Long id, String name, String category, String brand, Double price, 
	                   String description, Integer stockQuantity, String imageUrl, String specifications) {
	        this.id = id;
	        this.name = name;
	        this.category = category;
	        this.brand = brand;
	        this.price = price;
	        this.description = description;
	        this.stockQuantity = stockQuantity;
	        this.imageUrl = imageUrl;
	        this.specifications = specifications;
	    }
	    
	    // Getters and Setters
	    public Long getId() {
	        return id;
	    }
	    
	    public void setId(Long id) {
	        this.id = id;
	    }
	    
	    public String getName() {
	        return name;
	    }
	    
	    public void setName(String name) {
	        this.name = name;
	    }
	    
	    public String getCategory() {
	        return category;
	    }
	    
	    public void setCategory(String category) {
	        this.category = category;
	    }
	    
	    public String getBrand() {
	        return brand;
	    }
	    
	    public void setBrand(String brand) {
	        this.brand = brand;
	    }
	    
	    public Double getPrice() {
	        return price;
	    }
	    
	    public void setPrice(Double price) {
	        this.price = price;
	    }
	    
	    public String getDescription() {
	        return description;
	    }
	    
	    public void setDescription(String description) {
	        this.description = description;
	    }
	    
	    public Integer getStockQuantity() {
	        return stockQuantity;
	    }
	    
	    public void setStockQuantity(Integer stockQuantity) {
	        this.stockQuantity = stockQuantity;
	    }
	    
	    public String getImageUrl() {
	        return imageUrl;
	    }
	    
	    public void setImageUrl(String imageUrl) {
	        this.imageUrl = imageUrl;
	    }
	    
	    public String getSpecifications() {
	        return specifications;
	    }
	    
	    public void setSpecifications(String specifications) {
	        this.specifications = specifications;
	    }
	    
	    // toString method (optional but useful for debugging)
	    @Override
	    public String toString() {
	        return "Product{" +
	                "id=" + id +
	                ", name='" + name + '\'' +
	                ", category='" + category + '\'' +
	                ", brand='" + brand + '\'' +
	                ", price=" + price +
	                ", description='" + description + '\'' +
	                ", stockQuantity=" + stockQuantity +
	                ", imageUrl='" + imageUrl + '\'' +
	                ", specifications='" + specifications + '\'' +
	                '}';
	    }
}
