package org.example.swaggerproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class SwaggerProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(SwaggerProjectApplication.class, args);
    }

}
