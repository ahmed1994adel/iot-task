package com.example.iot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Component;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@SpringBootApplication
@EnableSwagger2
public class IotApplication {

    public static void main(String[] args) {

        try {
            SpringApplication.run(IotApplication.class, args);
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

}
