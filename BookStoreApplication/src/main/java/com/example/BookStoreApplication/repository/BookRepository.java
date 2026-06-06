package com.example.BookStoreApplication.repository;

import org.springframework.stereotype.Repository;

@Repository
public class BookRepository {
    public String findAllBook(){
        return "book1, book2, book3";
    }
    public void saveOrder(String bookName){
        System.out.println("order saved for book"+bookName);
    }
}
