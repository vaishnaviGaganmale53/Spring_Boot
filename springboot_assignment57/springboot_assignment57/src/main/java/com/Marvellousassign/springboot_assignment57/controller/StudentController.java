package com.Marvellousassign.springboot_assignment57.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {

    @GetMapping("/hello")
    public String hello() {
        return "Welcome to Marvellous Student API";
    }

    @GetMapping("/{id}")
    public String studentById(@PathVariable String id) {
        return "Student id: " + id;
    }
}