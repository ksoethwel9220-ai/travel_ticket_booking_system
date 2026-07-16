module com.technortal.Hotel_Booking_System {
	requires javafx.controls;
	requires javafx.fxml;
	requires java.desktop;
	requires jdk.jfr;
	requires spring.jdbc;
	requires com.zaxxer.hikari;
	requires spring.beans;
	requires static lombok;
	requires java.management;

	opens com.technortal.Hotel_Booking_System to javafx.fxml;

	exports com.technortal.Hotel_Booking_System;
	exports com.technortal.Hotel_Booking_System.Common;

	opens com.technortal.Hotel_Booking_System.Common to javafx.fxml;

	exports com.technortal.Hotel_Booking_System.controller;
	exports com.technortal.Hotel_Booking_System.entity;

	opens com.technortal.Hotel_Booking_System.controller to javafx.fxml;
}