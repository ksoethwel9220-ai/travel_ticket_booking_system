package com.technortal.Hotel_Booking_System.controller;

import com.technortal.Hotel_Booking_System.Common.CommonUtil;
import com.technortal.Hotel_Booking_System.Dao.AddMiddleClassPackageDao;
import com.technortal.Hotel_Booking_System.Dao.MiddleRoomPackageDao;
import com.technortal.Hotel_Booking_System.entity.Add_Middle_Class_Package;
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

public class AddMiddleClassRoomController {
    private AddMiddleClassPackageDao addMiddleClassPackageDao = new AddMiddleClassPackageDao();
    private Add_Middle_Class_Package add_middle_class_package = new Add_Middle_Class_Package();
    private MiddleRoomPackageDao middleRoomPackageDao = new MiddleRoomPackageDao();
    private ObservableList<Add_Middle_Class_Package> addMiddleClassPackageObservableList = FXCollections.observableArrayList();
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
    private Label middleClassRoomPackage;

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
    void oKBtnClicked(ActionEvent event) {
        System.out.println("Ok and add data into db");
        System.out.println(roomNoField.getText());
        int  roomNo = 0;
        if(roomNoField.getText().isEmpty() ){
            roomNo = 0;
        }else{
            roomNo = Integer.parseInt(roomNoField.getText());
        }
        add_middle_class_package.setRoomNo(roomNo);
        add_middle_class_package.setPackageName(packageField.getText());
        add_middle_class_package.setCheckIn(checkInField.getText());
        add_middle_class_package.setCheckOut(checkOutField.getText());
        System.out.println(" Price :"+ priceField.getText() );
        double  price = 0;
        if(priceField.getText().isEmpty() ){
            price = 0;
        }else{
            price = Double.parseDouble(priceField.getText());
        }

        add_middle_class_package.setPrice(price);
        addMiddleClassPackageDao.insertMiddleClassPackage(add_middle_class_package);
        oKBtn.setOnAction(event1 -> {
            try {
                showOkPanel(add_middle_class_package);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        ((Stage)oKBtn.getScene().getWindow()).close();
    }

    public void giveAddMiddleClassPackage(Add_Middle_Class_Package add_middle_class_package){
        this.add_middle_class_package = add_middle_class_package;
        roomNoField.setText(String.valueOf(add_middle_class_package.getRoomNo()));
        packageField.setText(add_middle_class_package.getPackageName());
        checkInField.setText(add_middle_class_package.getCheckIn());
        checkOutField.setText(add_middle_class_package.getCheckOut());
        priceField.setText(String.valueOf(add_middle_class_package.getPrice()));
    }
    private void loadMiddleClassPackage(){
        List<Add_Middle_Class_Package> addMiddleClassPackagesview = addMiddleClassPackageDao.getAllPackage();
        addMiddleClassPackageObservableList.addAll(addMiddleClassPackagesview);
        AddMiddleClassRoomController.TableView.setItems(addMiddleClassPackageObservableList);
    }
    private void showOkPanel(Add_Middle_Class_Package add_middle_class_package) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/technortal/Hotel_Booking_System/Common/controller/AddMiddle-ClassRoom.fxml"));
        Parent parent = CommonUtil.LoadFxmlLayout("AddMiddle-ClassRoom.fxml");
        AddMiddleClassRoomController addMiddleClassRoomController = fxmlLoader.getController();
        addMiddleClassRoomController.giveAddMiddleClassPackage(add_middle_class_package);
        Stage stage = new Stage();
        stage.setScene(new Scene(parent));
        stage.setTitle("Add Middle-Class Room Package");
        stage.setResizable(false);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.show();

        loadMiddleClassPackage();
    }

    private class TableView {
        public static void setItems(ObservableList<Add_Middle_Class_Package> addMiddleClassPackageObservableList) {
        }
    }
}
