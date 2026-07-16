package com.technortal.Hotel_Booking_System.controller;

import com.technortal.Hotel_Booking_System.Dao.NormalRoomPackageDao;
import com.technortal.Hotel_Booking_System.entity.Normal_room_Package;
import com.technortal.Hotel_Booking_System.entity.Package;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.stage.Stage;
import java.util.List;

public class NormalRoomEditController {

    @FXML
    private TableColumn<Normal_room_Package,Void> actionColumn;

    @FXML
    private TableColumn<Normal_room_Package,Integer> checkInColumn;

    @FXML
    private TableColumn<Normal_room_Package, Integer> checkOutColumn;

    @FXML
    private TableColumn<Normal_room_Package,String > packageName;

    @FXML
    private TableColumn<Normal_room_Package,Double> priceColumn;

    @FXML
    private TableColumn<Normal_room_Package,Integer> roomNoColumn;

    @FXML
    private Button saveBtn;

    @FXML
    private Button cancelBtn;

    @FXML
    void cancelBtnClicked(ActionEvent event) {
        ((Stage)cancelBtn.getScene().getWindow()).close();
    }

    @FXML
    void saveBtnClicked(ActionEvent event) {
    }

    @FXML
    private javafx.scene.control.TableView<Normal_room_Package> TableView;
    private NormalRoomPackageDao normalroomPackageDao = new NormalRoomPackageDao();
    private ObservableList<Normal_room_Package> normalRoomPackageObservableList = FXCollections.observableArrayList();

    private void loadNormalRoomPackage() {
        List<Normal_room_Package> normalRoomPackageslist = normalroomPackageDao.getAllPackage();
        normalRoomPackageObservableList.addAll(normalRoomPackageslist);
        TableView.setItems(normalRoomPackageObservableList);
    }

}