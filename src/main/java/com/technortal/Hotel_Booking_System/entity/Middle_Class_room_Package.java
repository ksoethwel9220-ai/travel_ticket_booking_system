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
public class Middle_Class_room_Package {
	private int roomNo;
	private String packageName;
	private int checkIn;
	private int checkOut;
	private double price;
	private boolean action;
}
