package com.example.book_demo;

import org.hibernate.Session;
import com.example.entity.Book;
import com.example.util.HibernateUtil;

public class App {

    public static void main(String[] args) {

        Session session = HibernateUtil.getFactory().openSession();

        // Fetch book by ISBN
        Book book = session.get(Book.class, "101");

        if (book != null) {
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.println("Price: " + book.getPrice());
        } else {
            System.out.println("Book not found");
        }

        session.close();
    }
}