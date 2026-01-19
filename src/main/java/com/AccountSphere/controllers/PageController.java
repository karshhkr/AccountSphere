package com.AccountSphere.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PageController {
    @RequestMapping("/home")
 public String home(Model model){
    //Setting attributes to be used in the view by sending dyanamic data
    model.addAttribute("message", "Welcome to AccountSphere!"); 
    model.addAttribute("github","https://github.com/karshhkr?tab=repositories" );
    model.addAttribute("email", "https://mail.google.com/mail/u/0/#inbox");
    System.out.println("Home Page Handler");
return "home";
 }
}
