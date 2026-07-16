package com.technortal.Hotel_Booking_System.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Add_Normal_Package {
	private int roomNo;
	private String packageName;
	private String checkIn;
	private String checkOut;
	private double price;

}
