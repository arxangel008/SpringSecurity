package com.security.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/auth", produces = {"application/json; charset=UTF-8"})
@PreAuthorize("isAuthenticated()")
public class MainController {

    @RequestMapping(method = RequestMethod.GET)
    public String getHello() {
        return "Hello";
    }
}
