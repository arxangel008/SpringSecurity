package com.security.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/auth", produces = {"application/json; charset=UTF-8"})
public class MainController {

    @RequestMapping(method = RequestMethod.GET)
    public String getHello() {
        return "Hello";
    }
}
