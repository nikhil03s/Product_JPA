package com.product.ProductManger;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;



@SpringBootApplication
public class ProductMangerApplication {

	public static void main(String[] args) {
		ApplicationContext context= SpringApplication.run(ProductMangerApplication.class, args);
		
		ProductServices services =context.getBean(ProductServices.class);  //IOCD Depnednice Injection
		
		
		//Adding product into db and application
		services.addProduct(new Product("Nokia","Mobile",2026));		
		
		
		// Fetching all Products
		List<Product> products= services.getAllProducts();
		for(Product ps:products)
		{
		System.out.println(ps);
		}
	}

}
