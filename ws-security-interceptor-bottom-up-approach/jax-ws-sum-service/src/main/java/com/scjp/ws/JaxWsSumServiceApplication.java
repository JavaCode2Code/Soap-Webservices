package com.scjp.ws;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ImportResource;

@SpringBootApplication
@ImportResource("classpath:WEB-INF/cxf-servlet.xml")
public class JaxWsSumServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(JaxWsSumServiceApplication.class, args);
    }

}
