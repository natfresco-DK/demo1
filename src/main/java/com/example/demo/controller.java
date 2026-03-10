package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class controller {
    @GetMapping("/welcome")
    public String firstEndpoint(){
        return "welcome";
    }
}
