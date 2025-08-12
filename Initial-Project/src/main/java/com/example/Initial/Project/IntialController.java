package com.example.Initial.Project;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IntialController {
    @GetMapping("/hello")
    public String MyFunction()
    {
        return "Spring Boot is here";
    }
}
