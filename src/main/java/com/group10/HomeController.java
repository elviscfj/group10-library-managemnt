package com.group10;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of("status", "ok", "app", "Group 10 - Library Management");
    }

    @GetMapping("/api/books")
    public List<Map<String, Object>> books() {
        return List.of(
            Map.of("id", 1, "title", "Clean Code", "author", "Robert C. Martin", "available", true),
            Map.of("id", 2, "title", "The Pragmatic Programmer", "author", "Hunt & Thomas", "available", false)
        );
    }
}
