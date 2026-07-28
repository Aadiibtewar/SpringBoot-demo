package com.ai.profile_demo.service;

import org.springframework.stereotype.Service;

@Service
// If no profile is active, Spring uses the default profile. without @profile 
public class EmailService {

	public void sendEmail() {
		System.out.println("email sent");
	}
}
