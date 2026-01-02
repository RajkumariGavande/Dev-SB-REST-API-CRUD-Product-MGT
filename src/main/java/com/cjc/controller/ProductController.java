package com.cjc.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.model.Product;
import com.cjc.model.Products;
import com.cjc.service.ProductService;

@RestController
@RequestMapping("/api")
public class ProductController {

	@Autowired
	private ProductService productService;

	// add data into database
	@PostMapping(value = "/addProduct")
	public String addProduct(@RequestBody Product product) {
		productService.addProducts(product);
		return "Record added Successfully!";
	}

	// fetching data from database using Id
	@GetMapping(value = "/getProduct/{id}", produces = { "application/json" })
	public Product getProductByID(@PathVariable int id) {
		System.out.println("Fetching data for Prdouct ID:" + id);
		Product dbproduct = productService.getProduct(id);
		return dbproduct;
	}

	// fetching all data
	@GetMapping("/getProducts")
	public List<Product> getAllProducts() {
		return productService.getAllProducts();
	}

    //fetching all data in the form of xml data
	@GetMapping("/getProducts-xml")
	public List<Product> getAllProductsXml() {
		List<Product> list = productService.getAllProducts();
		Products products = new Products();
		products.setList(list);
		return list;

	}

	// deleting data from database by id
	@DeleteMapping("/deleteProduct/{id}")
	public String deleteProduct(@PathVariable int id) {
		productService.deleteProduct(id);
		return "Record of given id is deleted successfully";
	}

	// overall update a record
	@PutMapping("/updateProduct/{id}")
	public Product updateProduct(@PathVariable int id, @RequestBody Product product) {

		return productService.updateProduct(id, product);

	}

	//partial update record
	@PatchMapping(value="/editProduct/{id}")
	public Product editProduct(@PathVariable int id, @RequestBody Product product) {

		return productService.editProduct(id, product);
	}
	
	//pagination 
	//how many records display on a single page
	@GetMapping("/products/page/{pageNumber}/size/{pageSize}")
	public List<Product> getProductsByPagination(@PathVariable int pageNumber,@PathVariable int pageSize){
		
		List<Product> prodList=productService.getAllProductsByPagination(pageNumber,pageSize);
		 
		return prodList;
		
	}
	
	//sorting
	@GetMapping("/getProducts/SortByPrice")
	public List<Product> getProductSortedByPrice(@RequestParam(defaultValue = "asc") String direction){
		
		return productService.getProductsSortedByPrice(direction);
	}
	
	//searching
	@GetMapping("/getProducts/searchByName/{name}")
	public List<Product> getProductsByName(@PathVariable String name){
		
		return productService.getProductsByName(name);
	}
	
	//filtering data according to category and min max price
	@GetMapping("/getProducts/filter")
	public List<Product> getProductsByFilter(@RequestParam(required = false) String category,@RequestParam(required = false) Double minPrice,@RequestParam(required = false) Double maxPrice){
		
		Map<String, String> filters=new HashMap<>();
		
		if(category !=null && !category.isEmpty()) {
			filters.put("category",category);
		}
		if(minPrice !=null) {
			filters.put("minPrice",String.valueOf(minPrice));
		}
		if(maxPrice!=null) {
			filters.put("maxPrice", String.valueOf(maxPrice));
		}
		
		return productService.getProductByFilter(filters);
		
	}

}
