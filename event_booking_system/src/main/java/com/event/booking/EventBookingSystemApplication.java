package com.event.booking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.event.booking")
public class EventBookingSystemApplication {
	public static void main(String[] args) {
		SpringApplication.run(EventBookingSystemApplication.class, args);
	}
}
