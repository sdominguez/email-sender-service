package com.example.soap;

import javax.jws.WebMethod;
import javax.jws.WebService;

@WebService(targetNamespace = "http://soap.example.com/")
public interface EmailService {

    @WebMethod
    public String sendEmail(String recipient, String messageBody);
}
