package com.example.icsr;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.stage.Stage;
import javafx.util.converter.IntegerStringConverter;
import javafx.util.converter.LocalDateStringConverter;
import javafx.util.converter.LocalTimeStringConverter;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ResourceBundle;

public class userCotroller implements Initializable {
    @FXML
    private TableView tableView;
    @FXML
    private TableColumn<Event, String> title;
    @FXML
    private TableColumn<Event, String> category;
    @FXML
    private TableColumn<Event, String> description;
    @FXML
    private TableColumn<Event, LocalDate> date;
    @FXML
    private TableColumn<Event, LocalTime> time;
    @FXML
    private TableColumn<Event, String> location;
    @FXML
    private TableColumn<Event, Integer> capacity;
    @FXML
    private TextField cannot;
    private Stage stage;
    private Scene welc;
    private Scene cart;
    private Scene past;

    public void welcSsene(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("WelcomePage.fxml"));
        stage =(Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        welc = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Event App");
        stage.setWidth(800);
        stage.setHeight(550);
        stage.setScene(welc);
        stage.show();

    }

    public void cartscene(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ConfirmationUSERpage.fxml"));
        stage =(Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        cart = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("cart");
        stage.setWidth(800);
        stage.setHeight(550);
        stage.setScene(cart);
        stage.show();
    }
    private static User user = new User();
    private ObservableList<Event> list = FXCollections.observableArrayList(user.eventArrayList);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        title.setCellValueFactory(new PropertyValueFactory<Event, String>("ETitle"));
        category.setCellValueFactory(new PropertyValueFactory<Event, String>("ECategory"));
        description.setCellValueFactory(new PropertyValueFactory<Event, String>("EDescreption"));
        date.setCellValueFactory(new PropertyValueFactory<Event, LocalDate>("EDate"));
        time.setCellValueFactory(new PropertyValueFactory<Event, LocalTime>("ETime"));
        location.setCellValueFactory(new PropertyValueFactory<Event, String>("ELocation"));
        capacity.setCellValueFactory(new PropertyValueFactory<Event, Integer>("EticketCapacity"));
        tableView.setItems(list);
        tableView.setEditable(false);
        title.setCellFactory(TextFieldTableCell.forTableColumn());
        category.setCellFactory(TextFieldTableCell.forTableColumn());
        description.setCellFactory(TextFieldTableCell.forTableColumn());
        date.setCellFactory(TextFieldTableCell.forTableColumn(new LocalDateStringConverter()));
        time.setCellFactory(TextFieldTableCell.forTableColumn(new LocalTimeStringConverter()));
        location.setCellFactory(TextFieldTableCell.forTableColumn());
        capacity.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));
    }

    public void addToCart(ActionEvent actionEvent) {
        ObservableList<Event> allEvents, singleEvent;
        allEvents = tableView.getItems();
        singleEvent = tableView.getSelectionModel().getSelectedItems();
        for (int i = 0; i < singleEvent.size(); i++) {
            if(singleEvent.get(i).getEticketCapacity()>0) {
                user.toCart(singleEvent.get(i).getETitle());
                cannot.setText("Added Successfully");
            }else {
                cannot.setText("NO Available Seat");
            }
        }
    }

    public void pastuserScene(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ExpiredUserEvents.fxml"));
        stage =(Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        past  = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("User dashboard");
        stage.setWidth(800);
        stage.setHeight(550);
        stage.setScene(past);
        stage.show();

    }
}
