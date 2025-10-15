package com.threga.threga.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloControllers {

    @GetMapping("/hello")
    public String HelloResponse() {
        return "Hello from Spring Server !!!";
    }
}
