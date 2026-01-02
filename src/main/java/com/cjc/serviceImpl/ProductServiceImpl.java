package com.cjc.serviceImpl;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import com.cjc.model.Product;
import com.cjc.repository.ProductRepository;
import com.cjc.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {
	@Autowired
	private ProductRepository productRepository;
	
//	public ProductServiceImpl(ProductRepository productRepository) {
//		this.productRepository=productRepository;
//	}

	@Override
	public Product addProducts(Product product) {
		Product dbProduct = productRepository.save(product);
		return dbProduct;
	}
	@Override
	public Product getProduct(int id) {
		if (productRepository.existsById(id)) {
			Product dbproduct = productRepository.findById(id).get();
			return dbproduct;
		}
		return null;
	}
	@Override
	public List<Product> getAllProducts() {
		return productRepository.findAll();
	}
	@Override
	public void deleteProduct(int id) {
		if (productRepository.existsById(id)) {
			productRepository.deleteById(id);
		}
		System.out.println("Record deleted Successfully");
	}
	
	@Override
	public Product updateProduct(int id, Product product) {
	   if(productRepository.existsById(id)) {
		  Product dbproduct = productRepository.findById(id).get();
		  dbproduct.setName(product.getName());
		  dbproduct.setPrice(product.getPrice());
		  productRepository.save(dbproduct);
		  return dbproduct;
	   }
		return null;
	}
	@Override
	public Product editProduct(int id, Product product) {
		if(productRepository.existsById(id)) {
			Product dbproduct = productRepository.findById(id).get();
			if(product.getName()!=null) {
				dbproduct.setName(product.getName());
			}
			if(product.getPrice()!=null) {
				dbproduct.setPrice(product.getPrice());
			}
			Product editedProduct=productRepository.save(dbproduct);
			return editedProduct;
		}
		return null;
	}
	@Override
	public List<Product> getAllProductsByPagination(int pageNumber, int pageSize) {
		Pageable page=PageRequest.of(pageNumber, pageSize);
		Page  data = productRepository.findAll(page);
		if(data.hasContent()) {
			List<Product> prodList = data.getContent();
			return prodList;
		}
		return  Collections.emptyList();
	}
	@Override
	public List<Product> getProductsSortedByPrice(String direction) {
		Sort sort;
		if(direction !=null && direction.equalsIgnoreCase("desc")) {
			sort = Sort.by(Direction.DESC,"price");
		}
		else {
			sort=Sort.by(Direction.ASC,"price");
		}
		return productRepository.findAll(sort);
	}
	@Override
	public List<Product> getProductsByName(String name) {
		
	List<Product>productList=productRepository.findByName(name);
	if(!productList.isEmpty()) {
		return productList;
	}
		return null;
	}

	@Override
	public List<Product> getProductByFilter(Map<String, String> filters) {
		
		String category = filters.get("category");
		Double minPrice=filters.get("minPrice")!=null ?Double.valueOf(filters.get("minPrice")):null;
		Double maxPrice=filters.get("maxPrice")!=null ?Double.valueOf(filters.get("maxPrice")):null;
		
		return productRepository.findByCategoryOrPriceBetween(category,minPrice,maxPrice);
	}
	
}

