package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class WelcomeController {
    @GetMapping("/welcome")
    public ModelAndView firstEndpoint(){
        ModelAndView mav = new ModelAndView("welcome");
        mav.addObject("welcome");
        return mav;
    }
}
