package com.technortal.Hotel_Booking_System.controller;

import com.technortal.Hotel_Booking_System.Common.CommonUtil;
import com.technortal.Hotel_Booking_System.Dao.AddLuxuryPackageDao;
import com.technortal.Hotel_Booking_System.Dao.LuxuryRoomPackageDao;
import com.technortal.Hotel_Booking_System.entity.Add_Luxury_Package;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.List;

public class AddLuxuryRoomController {

    private AddLuxuryPackageDao addLuxuryPackageDao = new AddLuxuryPackageDao();
    private Add_Luxury_Package add_luxury_package = new Add_Luxury_Package();
    private LuxuryRoomPackageDao luxuryRoomPackageDao = new LuxuryRoomPackageDao();
    private ObservableList<Add_Luxury_Package> addLuxuryPackageObservableList = FXCollections.observableArrayList();

    @FXML
    private Label Package;

    @FXML
    private Button cancelBtn;

    @FXML
    private Label checkIn;

    @FXML
    private TextField checkInField;

    @FXML
    private Label checkOut;

    @FXML
    private TextField checkOutField;

    @FXML
    private Label luxuryRoomPackage;

    @FXML
    private Button oKBtn;

    @FXML
    private TextField packageField;

    @FXML
    private Label price;

    @FXML
    private TextField priceField;

    @FXML
    private Label roomNo;

    @FXML
    private TextField roomNoField;

    @FXML
    void cancelBtnClicked(ActionEvent event) {
        ((Stage)cancelBtn.getScene().getWindow()).close();
    }

    @FXML
    public void oKBtnClicked(ActionEvent event) throws IOException {
        System.out.println("Ok and add data into db");
        System.out.println(roomNoField.getText());
        int  roomNo = 0;
        if(roomNoField.getText().isEmpty() ){
            roomNo = 0;
        }else{
            roomNo = Integer.parseInt(roomNoField.getText());
        }
        add_luxury_package.setRoomNo(roomNo);
        add_luxury_package.setPackageName(packageField.getText());
        add_luxury_package.setCheckIn(checkInField.getText());
        add_luxury_package.setCheckOut(checkOutField.getText());
        System.out.println(" Price :"+ priceField.getText() );
        double  price = 0;
        if(priceField.getText().isEmpty() ){
            price = 0;
        }else{
            price = Double.parseDouble(priceField.getText());
        }

        add_luxury_package.setPrice(price);
        addLuxuryPackageDao.insertLuxuryPackage(add_luxury_package);
        oKBtn.setOnAction(event1 -> {
            try {
                showOkPanel(add_luxury_package);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        ((Stage)oKBtn.getScene().getWindow()).close();
    };

    public void giveAddLuxuryPackage(Add_Luxury_Package add_luxury_package){
        this.add_luxury_package = add_luxury_package;
        roomNoField.setText(String.valueOf(add_luxury_package.getRoomNo()));
        packageField.setText(add_luxury_package.getPackageName());
        checkInField.setText(add_luxury_package.getCheckIn());
        checkOutField.setText(add_luxury_package.getCheckOut());
        priceField.setText(String.valueOf(add_luxury_package.getPrice()));
    }

    private void loadLuxuryPackage(){
        List<Add_Luxury_Package> addLuxuryPackagesview = addLuxuryPackageDao.getAllPackage();
        addLuxuryPackageObservableList.addAll(addLuxuryPackagesview);
        AddLuxuryRoomController.TableView.setItems(addLuxuryPackageObservableList);
    }

    private void showOkPanel(Add_Luxury_Package add_luxury_package) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/technortal/Hotel_Booking_System/Common/controller/AddLuxuryRoom.fxml"));
        Parent parent = CommonUtil.LoadFxmlLayout("AddLuxuryRoom.fxml");
        AddLuxuryRoomController addLuxuryRoomController = fxmlLoader.getController();
        addLuxuryRoomController.giveAddLuxuryPackage(add_luxury_package);
        Stage stage = new Stage();
        stage.setScene(new Scene(parent));
        stage.setTitle("Add Luxury room Package");
        stage.setResizable(false);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.show();

        loadLuxuryPackage();
    }

    private class TableView {
        public static void setItems(ObservableList<Add_Luxury_Package> addLuxuryPackageObservableList) {
        }
    }
}
