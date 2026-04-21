package com.example.demo10;

import org.springframework.web.bind.annotation.RestController;


import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;

@RestController
public class WelcomeController {


    @GetMapping("/name")
    public String name(){
        return "My name is Bayan" ;
    }

    @GetMapping("/age")
    public String age(){
        return "My age is 23" ;
    }

    @GetMapping("/check/ststus")
    public String checkStatus(){
        return "Everything is okey";
    }

    @GetMapping("/health")
    public String health(){
        return "Server health is up and running";
    }

    @GetMapping("/names")
    public ArrayList<String> displayArray(){
        ArrayList<String> names = new ArrayList<>();
       names.add("Amal");
       names.add("Reem");
       names.add("Noor");
       return names;
    }


}
