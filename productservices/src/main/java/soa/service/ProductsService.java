package soa.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import soa.models.Products;
import soa.repo.ProductsRepo;

@Service

public class ProductsService {
	
	ProductsRepo PR;
	 
	public ProductsService(ProductsRepo PR) {
		this.PR=PR;
	}
	
	public Object getAllProducts() {
		Map<String, Object> response = new HashMap<>();
		try {
			List<Products> carts = PR.findAll();
		      response.put("carts", carts);
			
		}catch (Exception e) {
			response.put("code", 500);
		      response.put("message", e.getMessage());
		}
		return response;
	}

}
