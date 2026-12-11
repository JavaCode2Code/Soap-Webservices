package com.scjp.soap.wsdlfirstapp.config;


import com.scjp.soap.wsdlfirstapp.ws.CustomerOrdersWsImpl;
import com.scjp.soap.wsdlfirstapp.ws.SiteHandler;
import jakarta.xml.ws.Endpoint;
import jakarta.xml.ws.handler.Handler;
import jakarta.xml.ws.soap.SOAPBinding;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class WebServiceConfig {
    @Autowired
    private Bus bus;


    @Bean
    public Endpoint endpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus,
                new CustomerOrdersWsImpl());
        SOAPBinding binding = (SOAPBinding) endpoint.getBinding();
        List<Handler> handlers = new ArrayList<>();
        handlers.add( new SiteHandler());
        binding.setHandlerChain(handlers);
        endpoint.publish("/customerOrdersService");
        return endpoint;
    }
}
