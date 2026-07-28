package com.ai.profile_demo.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")		//if in application.properties dev has active then this service class will fetch by spring boot
public class FakeEmailService {

    public void sendEmail() {
        System.out.println("Fake Email Sent");
    }

}