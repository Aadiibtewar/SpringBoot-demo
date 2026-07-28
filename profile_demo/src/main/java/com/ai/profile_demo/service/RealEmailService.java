package com.ai.profile_demo.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod") //if active profile is prod this class is fetch
public class RealEmailService {

    public void sendEmail() {
        System.out.println("Real Email Sent");
    }

}
