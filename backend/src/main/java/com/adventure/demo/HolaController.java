package com.adventure.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaController {

    @GetMapping("/test")
    public String hola() {
        return "¡Hello Worlddddd!";
    }
}