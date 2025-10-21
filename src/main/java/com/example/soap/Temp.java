package com.example.soap;

public class Temp {
    public static void main(String[] args) {
        String from = System.getenv("GMAIL_USER");
        String password = System.getenv("GMAIL_APP_PASSWORD");

        System.out.println(from);
        System.out.println(password);
    }
}
