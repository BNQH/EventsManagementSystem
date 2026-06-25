package com.example.icsr;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.converter.IntegerStringConverter;
import javafx.util.converter.LocalDateStringConverter;
import javafx.util.converter.LocalTimeStringConverter;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ResourceBundle;

public class cartController implements Initializable {
    @FXML
    private TableView<Event> tableView;
    @FXML
    private TableColumn<Event, String> title;
    @FXML
    private TableColumn<Event, LocalDate> date;
    @FXML
    private TableColumn<Event, LocalTime> time;
    @FXML
    private TextField ticketIdField;
    @FXML
    private Hyperlink myHyperlink;
    private Stage stage;
    private Scene ad;
    public void displayGeneratedTicketId() {
        Ticket ticket=new Ticket();
        String ticketId = ticket.generateTicketId();
        ticketIdField.setText("Your Reservation ID is :"+ticketId);
    }
    public void userScene(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("UserBookingPage.fxml"));
        stage =(Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        ad  = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("User dashboard");
        stage.setWidth(800);
        stage.setHeight(550);
        stage.setScene(ad);
        stage.show();
    }
    private  User user = new User(AppPaths.cartFile());
    private ObservableList<Event> list = FXCollections.observableArrayList(user.eventArrayList);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        title.setCellValueFactory(new PropertyValueFactory<Event, String>("ETitle"));
        date.setCellValueFactory(new PropertyValueFactory<Event, LocalDate>("EDate"));
        time.setCellValueFactory(new PropertyValueFactory<Event, LocalTime>("ETime"));
        tableView.setItems(list);
        tableView.setEditable(false);
        title.setCellFactory(TextFieldTableCell.forTableColumn());
        date.setCellFactory(TextFieldTableCell.forTableColumn(new LocalDateStringConverter()));
        time.setCellFactory(TextFieldTableCell.forTableColumn(new LocalTimeStringConverter()));
    }


    public void deleteev(ActionEvent actionEvent) {
        ObservableList<Event> allEvents, singleEvent;
        allEvents = tableView.getItems();
        singleEvent = tableView.getSelectionModel().getSelectedItems();
        for (int i = 0; i < singleEvent.size(); i++) {
            user.delete(singleEvent.get(i).getETitle());
        }
        singleEvent.forEach(allEvents::remove);
    }
}
