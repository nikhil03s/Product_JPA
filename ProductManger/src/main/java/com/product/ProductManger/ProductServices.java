package com.product.ProductManger;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductServices {
	
	@Autowired
	Database db;

	public void addProduct(Product p) {
		
			db.save(p);
	}

	public List<Product> getAllProducts() {
		
		return db.findAll();
		// TODO Auto-generated method stub
		
	}


}
