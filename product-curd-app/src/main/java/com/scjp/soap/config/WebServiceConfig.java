package com.scjp.soap.config;


import com.scjp.soap.service.ProductWs;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class WebServiceConfig {

	@Autowired
	private Bus bus;
	
	@Autowired
	private ProductWs productService;

	@Bean
	public jakarta.xml.ws.Endpoint endpoint() {
		Endpoint endpoint = new EndpointImpl(bus, productService);
		endpoint.publish("/products");
		return endpoint;

	}

}