package com.technortal;
import com.technortal.Hotel_Booking_System.UserManagementSystem;

public interface ApplicationLauncher {
    static void main (String...args){
        new UserManagementSystem(args);

    }
}
