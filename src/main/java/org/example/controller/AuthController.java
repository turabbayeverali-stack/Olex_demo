package org.example.controller;

import com.google.gson.JsonIOException;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.example.dto.LoginDto;
import org.example.dto.RegistrationDto;
import org.example.service.AuthService;

import java.time.LocalTime;
import java.util.NoSuchElementException;
import java.util.Properties;
import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.CompletableFuture;
import static org.example.util.Util.*;
import static org.example.util.Util.getInt;

public class AuthController {
    public void start() {
        while (true) {
            System.out.println("""
                    1. Sign in
                    2. Sign up
                    0. Exit""");

            switch (getInt("Choose one")) {
                case 1 -> {
                    login();
                }
                case 2 -> {
                    registration();
                }
                case 0 -> {
                    return;
                }
            }
        }
    }


private final static AuthService authService = AuthService.getInstance();
 private final static MainController main = MainController.getInstance();

    private void login() {

        try {
            System.out.println("Enter phone Number");
            Scanner scanner = new Scanner(System.in);
            String phoneNumber = scanner.nextLine();
            System.out.println("Enter password");
            String password = scanner.nextLine();
            boolean test = authService.login(new LoginDto(phoneNumber, password));
            if (test) {
                main.menu();
            } else {
                System.out.println(" Sorry login failed. Here is wrong !!! ");
            }
        }catch (NoSuchElementException e){
            e.printStackTrace();
        }

    }


    private void registration() {
        String fullName = getStr("Enter full name");
        String password = getStr("Create password");
        String phoneNumber = getStr("Enter your phoneNumber");
        String email = getStr("Enter email");

        boolean verification = verification(email);
        if (verification) {
            boolean test = authService.registration(new RegistrationDto( fullName,
                    password, phoneNumber, email));
            if (test) {
                System.out.println("Successfully");
            } else {
                System.out.println(" Here is wrong ");
            }
        }

    }

    private boolean verification(String email) {
        int num = new Random().nextInt(10000, 99999);

        sendMessage(email, num);

        LocalTime localTime = LocalTime.now().plusMinutes(1);

        int smsCode;
        try {

            smsCode = getInt("Enter verification code");
            if (num == smsCode) {
                if (localTime.isAfter(LocalTime.now())) {
                    return true;
                } else {
                    System.out.println("");
                    verification(email);
                }
            } else {
                System.out.println("sms code is wrong");
                return false;
            }

        }catch (JsonIOException e){
            e.printStackTrace();
        }
        return false;
    }


    private void sendMessage(String email, int num) {
        Properties properties = new Properties();
        properties.put("mail.smtp.host", "sandbox.smtp.mailtrap.io");
        properties.put("mail.smtp.port", "2525");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.auth", "true");

        String userName = "c04051106ec434";
        String password = "c59567e68ee34e";

        Session session = getSession(properties, userName, password);

        Message message = new MimeMessage(session);

        try {
            message.setSubject("This is subject");
            message.setContent("<h1 style=\"color:red;\"> Body of mail here: " + num + "    </h1>", "text/html");

            message.setFrom(new InternetAddress());

            message.setRecipient(Message.RecipientType.TO, new InternetAddress(email));
        } catch (MessagingException e) {

        }

        CompletableFuture.runAsync(() -> {
            try {
                Transport.send(message);
            } catch (MessagingException e) {

            }
        });
        System.out.println("Message sent successfully");
    }

    private static Session getSession(Properties properties, String username, String password) {

        return Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

    }
}
