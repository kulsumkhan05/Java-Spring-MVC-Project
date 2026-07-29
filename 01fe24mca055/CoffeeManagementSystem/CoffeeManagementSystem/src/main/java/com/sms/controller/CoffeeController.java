package com.sms.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.sms.model.Coffee;
import com.sms.service.CoffeeService;

@Controller
public class CoffeeController {

    @Autowired
    private CoffeeService service;

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session) {

        if(session.getAttribute("user") == null){
            return "redirect:/login";
        }

        return "dashboard";
    }

    @GetMapping("/addCoffee")
    public String addCoffee(HttpSession session) {

        if(session.getAttribute("user") == null){
            return "redirect:/login";
        }

        return "addCoffee";
    }

    @PostMapping("/saveCoffee")
    public String saveCoffee(@ModelAttribute Coffee coffee, HttpSession session) {

        if(session.getAttribute("user") == null){
            return "redirect:/login";
        }

        service.saveCoffee(coffee);
        return "redirect:/listCoffee";
    }

    @GetMapping("/listCoffee")
    public String listCoffee(Model model, HttpSession session) {

        if(session.getAttribute("user") == null){
            return "redirect:/login";
        }

        model.addAttribute("coffeeList", service.getAllCoffee());
        return "coffeeList";
    }

    @GetMapping("/deleteCoffee/{id}")
    public String deleteCoffee(@PathVariable int id, HttpSession session) {

        if(session.getAttribute("user") == null){
            return "redirect:/login";
        }

        service.deleteCoffee(id);
        return "redirect:/listCoffee";
    }
}