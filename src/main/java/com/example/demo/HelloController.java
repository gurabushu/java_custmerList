package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/api/greeting")
    public Map<String, String> hello(@RequestParam(defaultValue = "ゲスト") String name) {
        String message = String.format("こんにちは、%sさん！", name);
        return Collections.singletonMap("message", message);
    }

    
}

