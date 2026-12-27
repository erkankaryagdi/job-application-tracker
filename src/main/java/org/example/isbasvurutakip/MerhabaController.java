package org.example.isbasvurutakip;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MerhabaController {

    @GetMapping("/merhaba")
    public String merhaba() {
        return "Merhaba Erkan, Spring Boot çalışıyor!";
    }
}
