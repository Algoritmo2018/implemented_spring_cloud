package com.example.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dispositivos")
public class AlphaController {

    @GetMapping
    public List<String> getDispositivos() {
        return List.of("Alpha Phone X", "Alpha Watch S", "Alpha Tablet Pro");
    }
}
