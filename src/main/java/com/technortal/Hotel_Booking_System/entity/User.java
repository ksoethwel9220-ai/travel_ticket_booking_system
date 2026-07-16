package com.technortal.Hotel_Booking_System.entity;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString

public class User {
	private int userID;
	private String userName;
	private String email;
	private int password;
	private int phoneNumber;
	private LocalDateTime createDatetime;
	private LocalDateTime updateDatetime;

	public User() {
	}

}
