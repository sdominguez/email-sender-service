package com.example.soap;

import javax.xml.ws.Endpoint;

public class EmailServicePublisher {
    public static void main(String[] args) {
        Endpoint.publish("http://localhost:8082/ws/emailservice", new EmailServiceImp());
        System.out.println("Servicio de email publicado en http://localhost:8082/ws/emailservice?wsdl");
    }
}
