package com.example.relations.root;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class RootController {

    @GetMapping
    public RootDto root(){
        return new RootDto("Server is running");
    }

    @GetMapping("/health-check")
    public RootDto healthCheck(){
        return new RootDto("Health check, Ok!");
    }
}
