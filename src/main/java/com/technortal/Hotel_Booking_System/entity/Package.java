package com.technortal.Hotel_Booking_System.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
// Hotel
// Rooms -> Tier (Budget, Middle-Class, Luxury), Room Type
//

// Package -> id, Name, Price, Package_Status
public class Package {
	private int id;
	private String categories;
	private Double price;
	private Boolean packageStatus;
	private Boolean isDelete;
}

//RoomPackageDao -> findAllPackages, insertNewPackage, updatePackage, deletePackage

// 1, Daycation, 50000.00, true
// 2, Staycation, 60000,00, true
