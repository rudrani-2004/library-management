package com.spring.librarymanagement.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;


@Controller
public class PageController {
    @GetMapping("/") public String root(){ return "redirect:/libraries"; }
    @GetMapping("/gallery") public String gallery(){ return "gallery"; }
    @GetMapping("/contacts") public String contacts(){ return "contacts"; }
}
