package com.scjp.soap.service;


import com.scjp.soap.entity.Product;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

import java.util.List;

@WebService
public interface ProductWs {

	@WebMethod
    List<Product> getProducts();

	@WebMethod
    Product getProduct(int id);

	@WebMethod
	Product createProduct(Product product);

	@WebMethod
	Product updateProduct(Product product);

}