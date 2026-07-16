package com.technortal.Hotel_Booking_System.controller;

import com.technortal.Hotel_Booking_System.Common.CommonUtil;
import com.technortal.Hotel_Booking_System.Dao.AddNormalPackageDao;
import com.technortal.Hotel_Booking_System.Dao.NormalRoomPackageDao;
import com.technortal.Hotel_Booking_System.entity.Add_Normal_Package;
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

public class AddNormalRoomController {

    @FXML
    private Label Package;
    @FXML
    private Label checkIn;
    @FXML
    private Label checkOut;
    @FXML
    private Label price;
    @FXML
    private Label normaRoomPackage;

    @FXML
    private Button okBtn;
    @FXML
    private Button cancelBtn;

    @FXML
    private TextField roomNoField;
    @FXML
    private TextField packageField;
    @FXML
    private TextField checkInField;
    @FXML
    private TextField checkOutField;
    @FXML
    private TextField priceField;

  private AddNormalPackageDao addNormalPackageDao = new AddNormalPackageDao();

    private Add_Normal_Package add_normal_package = new Add_Normal_Package();
    private NormalRoomPackageDao normalRoomPackageDao = new NormalRoomPackageDao();
    private ObservableList<Add_Normal_Package> addNormalPackageObservableList = FXCollections.observableArrayList();


    public void okBtnClicked(ActionEvent event) throws IOException {
        System.out.println("Ok and add data into db");
        System.out.println(roomNoField.getText());
        int  roomNo = 0;
        if(roomNoField.getText().isEmpty() ){
            roomNo = 0;
        }else{
            roomNo = Integer.parseInt(roomNoField.getText());
        }
        add_normal_package.setRoomNo(roomNo);
        add_normal_package.setPackageName(packageField.getText());
        add_normal_package.setCheckIn(checkInField.getText());
        add_normal_package.setCheckOut(checkOutField.getText());
        System.out.println(" Price :"+ priceField.getText() );
        double  price = 0;
        if(priceField.getText().isEmpty() ){
            price = 0;
        }else{
            price = Double.parseDouble(priceField.getText());
        }

        add_normal_package.setPrice(price);
        addNormalPackageDao.insertNormalPackage(add_normal_package);
       okBtn.setOnAction(event1 -> {
                   try {
                       showOkPanel(add_normal_package);
                   } catch (IOException e) {
                       throw new RuntimeException(e);
                   }
               });
        ((Stage)okBtn.getScene().getWindow()).close();
    };

    public void cancelBtnClicked(ActionEvent event) {
        ((Stage)cancelBtn.getScene().getWindow()).close();
    }

    public void giveAddNormalPackage(Add_Normal_Package add_normal_package){
        this.add_normal_package = add_normal_package;
        roomNoField.setText(String.valueOf(add_normal_package.getRoomNo()));
        packageField.setText(add_normal_package.getPackageName());
        checkInField.setText(add_normal_package.getCheckIn());
        checkOutField.setText(add_normal_package.getCheckOut());
        priceField.setText(String.valueOf(add_normal_package.getPrice()));
    }

    private void loadNormalPackage(){
        List<Add_Normal_Package> addNormalPackagesview = addNormalPackageDao.getAllPackage();
        addNormalPackageObservableList.addAll(addNormalPackagesview);
        TableView.setItems(addNormalPackageObservableList);
    }

    private void showOkPanel(Add_Normal_Package add_normal_package) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/technortal/Hotel_Booking_System/Common/controller/AddNomalroom.fxml"));
        Parent parent = CommonUtil.LoadFxmlLayout("AddNomalroom.fxml");
        AddNormalRoomController addNormalRoomController = fxmlLoader.getController();
        addNormalRoomController.giveAddNormalPackage(add_normal_package);
        Stage stage = new Stage();
        stage.setScene(new Scene(parent));
        stage.setTitle("Add Normalroom Package");
        stage.setResizable(false);
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.show();

        loadNormalPackage();
    }

    private class TableView {
        public static void setItems(ObservableList<Add_Normal_Package> addNormalPackageObservableList) {
        }
    }
};

