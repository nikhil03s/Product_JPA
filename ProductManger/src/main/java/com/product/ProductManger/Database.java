package com.product.ProductManger;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Database extends JpaRepository<Product, Integer> {

	

}
