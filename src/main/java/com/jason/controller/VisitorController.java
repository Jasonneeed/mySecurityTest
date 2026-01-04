package com.jason.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/visitor")
public class VisitorController {

    @RequestMapping("/hello")
    public String hello() {
        return "Hello visitor";
    }
}
