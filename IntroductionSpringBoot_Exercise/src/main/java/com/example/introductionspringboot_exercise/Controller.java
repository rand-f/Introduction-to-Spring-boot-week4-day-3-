package com.example.introductionspringboot_exercise;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @GetMapping("/name")
    public String myName(){
        return "My name is Rand";
    }
    @GetMapping("/age")
    public String myAge(){
        return "My age is 22";
    }
    @GetMapping("/check/status")
    public String status(){
        return "everything is ok";
    }
    @GetMapping("/health")
    public String health(){
        return "the system is up and running";
    }
    @GetMapping("/names")
    public String [] names(){
        String [] names={"Rand","Fahad","Ali"};
        return names;
    }
}
