package com.quickcart;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class DataSeeder {
 @Bean CommandLineRunner seed(ProductRepository repo){return args->{
  if(repo.count()==0){
   repo.save(new Product("Classic Sneakers","Everyday comfort with a clean minimalist look.",1499,"Footwear","https://images.unsplash.com/photo-1542291026-7eec264c27ff",18));
   repo.save(new Product("Canvas Backpack","Lightweight backpack for college and travel.",899,"Accessories","https://images.unsplash.com/photo-1553062407-98eeb64c6a62",12));
   repo.save(new Product("Minimal Watch","A timeless everyday wristwatch.",2199,"Accessories","https://images.unsplash.com/photo-1523275335684-37898b6baf30",8));
   repo.save(new Product("Cotton T-Shirt","Soft regular-fit cotton tee.",499,"Clothing","https://images.unsplash.com/photo-1521572163474-6864f9cf17ab",25));
  }
 };}
}
