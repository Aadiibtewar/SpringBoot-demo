package com.ai.hibernate_demo.Entity;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class Address {

	private String houseNo;
	private String street;
	private String city;
	private String state;
	private String pincode;
}
