package com.radhe.my_mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class StudentController {

    @GetMapping("/hello")
    public String hello(Model model){
        model.addAttribute("message","Hello from Student Controller");
        return "hello";
    }
    @GetMapping("/world")
    public ModelAndView world(){
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("someKey","world From Student controller");
        modelAndView.setViewName("world");
        return modelAndView;
    }
}
