package com.scjp.soap.wsdlfirstapp.config;


import com.scjp.soap.wsdlfirstapp.ws.CustomerOrdersWsImpl;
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


    @Bean
    public Endpoint endpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus,
                new CustomerOrdersWsImpl());
        endpoint.publish("/customerOrdersService");
        return endpoint;
    }
}
