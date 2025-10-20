package com.ruralisproject.ruralis_app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class ProtectedController {

    @GetMapping("/api/protected")
    public Map<String,String> getProtectedData(){
        return Map.of("msg", "Você acessou dados protegidos!");
    }
}
