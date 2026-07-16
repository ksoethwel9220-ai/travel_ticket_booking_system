package com.technortal.Hotel_Booking_System.controller;

import com.technortal.Hotel_Booking_System.Common.CommonUtil;
import com.technortal.Hotel_Booking_System.Dao.*;
import com.technortal.Hotel_Booking_System.entity.*;
import com.technortal.Hotel_Booking_System.entity.Package;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;


public class HomeController implements Initializable {

    @FXML
    private VBox centerContainer;

    @FXML
    public Button settingBtn;

    @FXML
    private Button paymentMethodsBtn;

    @FXML
    public TableColumn <Package,String>statusColumn;

    @FXML
    public TableColumn <Package,Void> actionColumn;

    @FXML
    private Button personalDetailsBtnClicked;

    @FXML
    private Button settingBtnClicked;

    @FXML
    private Button logOutBtn;

    @FXML
    private Button paymentMethodsBtnClicked;

    @FXML
    private VBox TableParent;

    @FXML
    private javafx.scene.control.TableView<Add_Normal_Package> TableView;
    private Room_Package_Dao roomPackageDao = new Room_Package_Dao();
    private ObservableList<Package> roomPackageObservableList = FXCollections.observableArrayList();
    private NormalRoomPackageDao normalRoomPackageDao = new NormalRoomPackageDao();
    private LuxuryRoomPackageDao luxuryRoomPackageDao = new LuxuryRoomPackageDao();
    private MiddleRoomPackageDao middleRoomPackageDao = new MiddleRoomPackageDao();

    @Override
    public void initialize(URL Location, ResourceBundle resourceBundle) {
        showPackageButtons();
    }

    private void showPackageButtons() {

        FlowPane cardsPane = new FlowPane();
        cardsPane.setHgap(20);
        cardsPane.setVgap(20);
        cardsPane.setAlignment(Pos.TOP_LEFT);

        List<Package> packages = roomPackageDao.getAllPackage();

        for (Package p : packages) {

            VBox card = new VBox(10);
            card.getStyleClass().add("package-card");

            Label title = new Label(p.getCategories());
            title.getStyleClass().add("package-title");

            Button viewBtn = new Button("View Rooms");
            viewBtn.setOnAction(e -> showPackageTable(p));

            card.getChildren().addAll(title, viewBtn);
            cardsPane.getChildren().add(card);
        }

        cardsPane.getChildren().add(new Label(" "));

        centerContainer.getChildren().setAll(cardsPane);
    }

    private void showPackageTable(Package selectedPackage) {

        String category = selectedPackage.getCategories();
        System.out.println(category);

        switch (category) {
            case "Normal Room":
                showNormalRoomTable();
                break;

            case "Middle-Class Room":
                showMiddleClassRoomTable();
                break;

            case "Luxury Room":
                showLuxuryRoomTable();
                break;

            default:
                showPackageButtons();
        }
    }

    private void showNormalRoomTable() {

        Button backBtn = new Button("← Back");
        backBtn.setOnAction(e -> showPackageButtons());

        Button addBtn = new Button("Add Normal Room");
        addBtn.setOnAction( e-> {
            try {
                showNormalRoomForm();
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
                throw new RuntimeException(ex);
            }
        });

        HBox header = new HBox(10, backBtn, addBtn);
        header.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("Normal Rooms");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TableView<Normal_room_Package> tableView = new TableView<>();

        TableColumn<Normal_room_Package, Integer> roomNoCol =
                new TableColumn<>("Room No");
        roomNoCol.setCellValueFactory(new PropertyValueFactory<>("roomNo"));

        TableColumn<Normal_room_Package, String> packageCol =
                new TableColumn<>("Package");
        packageCol.setCellValueFactory(new PropertyValueFactory<>("packageName"));

        TableColumn<Normal_room_Package, Integer> checkInCol =
                new TableColumn<>("Check In");
        checkInCol.setCellValueFactory(new PropertyValueFactory<>("checkIn"));

        TableColumn<Normal_room_Package, Integer> checkOutCol =
                new TableColumn<>("Check Out");
        checkOutCol.setCellValueFactory(new PropertyValueFactory<>("checkOut"));

        TableColumn<Normal_room_Package, Double> priceCol =
                new TableColumn<>("Price");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));

        tableView.getColumns().addAll(
                roomNoCol, packageCol, checkInCol, checkOutCol, priceCol
        );

        tableView.setItems(
                FXCollections.observableArrayList(normalRoomPackageDao.getAllPackage())
        );

        VBox layout = new VBox(15, title, header, tableView);
        layout.setPadding(new Insets(10));

        centerContainer.getChildren().setAll(layout);
    }

    private void showNormalRoomForm() throws IOException {

        FXMLLoader fxmlLoader =
                new FXMLLoader(getClass().getResource("AddNomalroom.fxml"));

        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setResizable(false);
        stage.setTitle("Normal Room");
        stage.showAndWait();
    }

    private void showMiddleClassRoomTable() {

        Button backBtn = new Button("← Back");
        backBtn.setOnAction(e -> showPackageButtons());

        Button addBtn = new Button("Add Middle-Class Room");
        addBtn.setOnAction( e-> {
            try {
                showMiddleClassRoomForm();
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
                throw new RuntimeException(ex);
            }
        });

        HBox header = new HBox(10, backBtn, addBtn);
        header.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("Middle-Class Rooms");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TableView<Middle_Class_room_Package> tableView = new TableView<>();

        TableColumn<Middle_Class_room_Package, Integer> roomNoCol =
                new TableColumn<>("Room No");
        roomNoCol.setCellValueFactory(new PropertyValueFactory<>("roomNo"));

        TableColumn<Middle_Class_room_Package, String> packageCol =
                new TableColumn<>("Package");
        packageCol.setCellValueFactory(new PropertyValueFactory<>("packageName"));

        TableColumn<Middle_Class_room_Package, Integer> checkInCol =
                new TableColumn<>("Check In");
        checkInCol.setCellValueFactory(new PropertyValueFactory<>("checkIn"));

        TableColumn<Middle_Class_room_Package, Integer> checkOutCol =
                new TableColumn<>("Check Out");
        checkOutCol.setCellValueFactory(new PropertyValueFactory<>("checkOut"));

        TableColumn<Middle_Class_room_Package, Double> priceCol =
                new TableColumn<>("Price");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));

        tableView.getColumns().addAll(
                roomNoCol, packageCol, checkInCol, checkOutCol, priceCol
        );

        tableView.setItems(
                FXCollections.observableArrayList(middleRoomPackageDao.getAllPackage())
        );

        VBox layout = new VBox(15, title, header, tableView);
        layout.setPadding(new Insets(10));

        centerContainer.getChildren().setAll(layout);
    }

    private void showMiddleClassRoomForm() throws IOException {

        FXMLLoader fxmlLoader =
                new FXMLLoader(getClass().getResource("AddMiddleClassRoom.fxml"));

        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setResizable(false);
        stage.setTitle("Middle-Class Room");
        stage.showAndWait();
    }

    private void showLuxuryRoomTable() {

        Button backBtn = new Button("← Back");
        backBtn.setOnAction(e -> showPackageButtons());

        Button addBtn = new Button("Add Luxury Room");
        addBtn.setOnAction( e-> {
            try {
                showLuxuryRoomForm();
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
                throw new RuntimeException(ex);
            }
        });


        HBox header = new HBox(10, backBtn, addBtn);
        header.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("Luxury Rooms");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TableView<Luxury_room_Package> tableView = new TableView<>();

        TableColumn<Luxury_room_Package, Integer> roomNoCol =
                new TableColumn<>("Room No");
        roomNoCol.setCellValueFactory(new PropertyValueFactory<>("roomNo"));

        TableColumn<Luxury_room_Package, String> packageCol =
                new TableColumn<>("Package");
        packageCol.setCellValueFactory(new PropertyValueFactory<>("packageName"));

        TableColumn<Luxury_room_Package, Integer> checkInCol =
                new TableColumn<>("Check In");
        checkInCol.setCellValueFactory(new PropertyValueFactory<>("checkIn"));

        TableColumn<Luxury_room_Package, Integer> checkOutCol =
                new TableColumn<>("Check Out");
        checkOutCol.setCellValueFactory(new PropertyValueFactory<>("checkOut"));

        TableColumn<Luxury_room_Package, Double> priceCol =
                new TableColumn<>("Price");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));

        tableView.getColumns().addAll(
                roomNoCol, packageCol, checkInCol, checkOutCol, priceCol
        );

        tableView.setItems(
                FXCollections.observableArrayList(luxuryRoomPackageDao.getAllPackage())
        );

        VBox layout = new VBox(15, title, header, tableView);
        layout.setPadding(new Insets(10));

        centerContainer.getChildren().setAll(layout);
    }

    private void showLuxuryRoomForm() throws IOException {

        FXMLLoader fxmlLoader =
                new FXMLLoader(getClass().getResource("AddLuxuryRoom.fxml"));

        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setResizable(false);
        stage.setTitle("Luxury Room");
        stage.showAndWait();
    }

    @FXML
    void logOutBtnClicked(ActionEvent event) {
        logOutBtn.setOnAction(e -> handleLogout());
    }

    private void handleLogout() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Logout");
        alert.setHeaderText("Confirm Logout");
        alert.setContentText("Are you sure you want to logout?");

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            logout();
        }
    }

    private void logout() {
        try {
            // Close current window
            Stage currentStage = (Stage) logOutBtn.getScene().getWindow();
            currentStage.close();

            FXMLLoader fxmlLoader =
                    new FXMLLoader(getClass().getResource("login.fxml"));

            CommonUtil.getPrimaryStage()
                    .setScene(new Scene(fxmlLoader.load()));
            // Open Login window

            Stage loginStage = new Stage();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("login.fxml"));
            Scene scene = new Scene(loader.load());

            loginStage.setTitle("Login");
            loginStage.setScene(scene);
            loginStage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}

