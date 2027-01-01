package com.example.bookinventory.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class demo2 {

    @GetMapping("/demoi")
    public static void demo2()
    {
        System.out.println("Hello");
    }
}
