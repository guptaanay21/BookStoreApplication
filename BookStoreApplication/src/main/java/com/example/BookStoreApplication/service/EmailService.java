package com.example.BookStoreApplication.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class EmailService {
    @Async
    public void sendEmail(String bookName){
        System.out.println("order confirm for book"+bookName);
    }
}
