package com.technortal.Hotel_Booking_System.controller;

import com.technortal.Hotel_Booking_System.entity.Room_Booking_List;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;

public class RoomBookingListController {

    @FXML
    private TableColumn<Room_Booking_List,Integer> bookingRoomQtyColumn;

    @FXML
    private Button cancleBtn;

    @FXML
    private TableColumn<Room_Booking_List,Integer> checkInColumn;

    @FXML
    private TableColumn<Room_Booking_List,Integer> checkOutColumn;

    @FXML
    private Button okBtn;

    @FXML
    private TableColumn<Room_Booking_List, String> packageNameColumn;

    @FXML
    private TableColumn<Room_Booking_List, Double> priceColumn;

    @FXML
    private TableColumn<Room_Booking_List, Integer> roomNoColumn;

    @FXML
    private TableColumn<Room_Booking_List, Double> totalPriceColumn;

    @FXML
    void cancleBtnClicked(ActionEvent event) {

    }

    @FXML
    void okBtnClicked(ActionEvent event) {

    }

}
