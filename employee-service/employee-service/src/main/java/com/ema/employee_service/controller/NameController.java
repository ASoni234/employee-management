package com.ema.employee_service.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/name")
public class NameController {

    @RequestMapping("/name")
    public String getName() {
        return "Aakash";
    }
}
