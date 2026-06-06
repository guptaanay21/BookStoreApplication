package com.example.BookStoreApplication.controller;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProfileController {
    private final String dataSource;
    public  ProfileController (@Qualifier("devDataSource") String dataSource){
        this.dataSource=dataSource;
    }
    @GetMapping()
    public String showActiveProfile(){
        return "currect active profile"+dataSource;
    }
}
