package com.example.soap;

import com.example.soap.client.EmailServiceImpService;
import com.example.soap.client.EmailService;

public class EmailClient {
    public static void main(String[] args) {
        System.out.println("Estoy en EmailClient....");

        EmailServiceImpService service = new EmailServiceImpService();

        EmailService emailService = service.getEmailServiceImpPort();

        String result = emailService.sendEmail("sauldominguez@uv.mx", "Este es un mensaje de prueba.");
        System.out.println(result);
    }
}
