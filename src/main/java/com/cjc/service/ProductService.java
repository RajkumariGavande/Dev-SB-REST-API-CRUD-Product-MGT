package com.cjc.service;

import java.util.List;
import java.util.Map;

import com.cjc.model.Product;

public interface ProductService {

	Product addProducts(Product product);

    Product getProduct(int id);

    List<Product> getAllProducts();

	void deleteProduct(int id);

	Product updateProduct(int id, Product product);

	Product editProduct(int id, Product product);

	List<Product> getAllProductsByPagination(int pageNumber, int pageSize);

    List<Product> getProductsSortedByPrice(String direction);

	List<Product> getProductsByName(String name);

	List<Product> getProductByFilter(Map<String, String> filters);

	

	

}
