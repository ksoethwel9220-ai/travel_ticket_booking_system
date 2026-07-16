package com.technortal.Hotel_Booking_System.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Add_Luxury_Package {
	private int roomNo;
	private String packageName;
	private String checkIn;
	private String checkOut;
	private double price;
}
