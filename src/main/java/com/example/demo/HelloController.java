package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/greet")
    public Map<String, String> greet(@RequestParam String name) {
        String message = "こんにちは、" + name + "さん！";
        return Collections.singletonMap("message", message);
    }

    
}

