package com.technortal.Hotel_Booking_System.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString

public class Room_Booking_List {
	private int roomNo;
	private String packageName;
	private int checkIn;
	private int checkOut;
	private double price;
	private int bookingRoomQty;
	private double totalPrice;

	public Room_Booking_List() {

	};
}
