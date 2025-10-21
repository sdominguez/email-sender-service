package com.example.soap;

import javax.xml.namespace.QName;
import javax.xml.ws.Service;
import java.net.URL;

public class EmailClientManual {
    public static void main(String[] args) throws Exception {
        URL wsdlURL = new URL("http://localhost:8082/ws/emailservice?wsdl");

        QName qname = new QName("http://soap.example.com/", "EmailServiceImpService");

        Service service = Service.create(wsdlURL, qname);
        EmailService emailService = service.getPort(EmailService.class);

        String result = emailService.sendEmail("dguezs@gmail.com","Mensajillo de soap");
        System.out.println(result);
    }
}
