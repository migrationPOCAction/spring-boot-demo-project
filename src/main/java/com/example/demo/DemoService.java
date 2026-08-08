package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class DemoService {

    public String getServiceGreeting() {
        return "Service says hello! Updated!";
    }

    public String getAnotherServiceMessage() {
        return "Another message from the service.";
    }
}
