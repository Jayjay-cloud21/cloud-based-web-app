package com.cloudweb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//@RestController
@SpringBootApplication
public class cloudApplication {
//    @RequestMapping("/")
//    String index() {
//        return "Hello World";
//    }

    public static void main(String[] args)
    {
        SpringApplication.run(cloudApplication.class, args);
    }
}
