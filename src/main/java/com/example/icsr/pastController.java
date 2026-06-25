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
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class pastController implements Initializable {
    @FXML
    private TableView<Event> tableView;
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
    private TextField eventTitle;
    @FXML
    private TextField eventCategory;
    @FXML
    private TextField eventDescription;
    @FXML
    private TextField eventDate;
    @FXML
    private TextField eventTime;
    @FXML
    private TextField eventLocation;
    @FXML
    private TextField eventCapacity;

    private Stage stage;
    private Scene welc;
    private Scene upcom;

    @FXML
    public void welcScene(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("WelcomePage.fxml"));
        stage =(Stage)((Node)event.getSource()).getScene().getWindow();
        welc = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Event App");
        stage.setWidth(800);
        stage.setHeight(600);
        stage.setScene(welc);
        stage.show();
    }
    public void upcomingbotton(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ADDING EVENT Edited.fxml"));
        stage =(Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        upcom = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Event App");
        stage.setWidth(800);
        stage.setHeight(600);
        stage.setScene(upcom);
        stage.show();
    }
   private static Admin admin = new Admin(AppPaths.pastDataFile());
    ObservableList<Event> list = FXCollections.observableArrayList(admin.eventArrayList);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        title.setCellValueFactory(new PropertyValueFactory<Event, String>("ETitle"));
        category.setCellValueFactory(new PropertyValueFactory<Event, String>("ECategory"));
        description.setCellValueFactory(new PropertyValueFactory<Event, String>("EDescreption"));
        date.setCellValueFactory(new PropertyValueFactory<Event, LocalDate>("EDate"));
        time.setCellValueFactory(new PropertyValueFactory<Event, LocalTime>("ETime"));
        location.setCellValueFactory(new PropertyValueFactory<Event, String>("ELocation"));
        capacity.setCellValueFactory(new PropertyValueFactory<Event, Integer>("EticketCapacity"));
        tableView.getItems().clear();
        tableView.setItems(list);
        tableView.setEditable(true);
        title.setCellFactory(TextFieldTableCell.forTableColumn());
        category.setCellFactory(TextFieldTableCell.forTableColumn());
        description.setCellFactory(TextFieldTableCell.forTableColumn());
        date.setCellFactory(TextFieldTableCell.forTableColumn(new LocalDateStringConverter()));
        time.setCellFactory(TextFieldTableCell.forTableColumn(new LocalTimeStringConverter()));
        location.setCellFactory(TextFieldTableCell.forTableColumn());
        capacity.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));

    }
    public void addButton(ActionEvent actionEvent) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate localDate = LocalDate.parse(eventDate.getText(), dateTimeFormatter);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        LocalTime localTime = LocalTime.parse(eventTime.getText(), formatter);

        Event event = new Event(eventTitle.getText(), eventCategory.getText(), eventDescription.getText(), localDate, localTime, eventLocation.getText(), Integer.parseInt(eventCapacity.getText()));
        tableView.getItems().add(event);
        admin.addEvent(eventTitle.getText(), eventCategory.getText(), eventDescription.getText(), localDate, localTime, eventLocation.getText(), Integer.parseInt(eventCapacity.getText()));
        eventTitle.setText("");
        eventCategory.setText("");
        eventDescription.setText("");
        eventDate.setText("");
        eventTime.setText("");
        eventLocation.setText("");
        eventCapacity.setText("");
    }


    public void deleteButton(ActionEvent actionEvent) {

        ObservableList<Event> allEvents, singleEvent;
        allEvents = tableView.getItems();
        singleEvent = tableView.getSelectionModel().getSelectedItems();
        for (int i = 0; i < singleEvent.size(); i++) {
            admin.deleteEvent(singleEvent.get(i).getETitle());
        }
        singleEvent.forEach(allEvents::remove);

    }

    public void titleEdit(TableColumn.CellEditEvent<Event, String> eventStringCellEditEvent) {
        Event eev = tableView.getSelectionModel().getSelectedItem();
        eev.setETitle(eventStringCellEditEvent.getNewValue());
        ObservableList<Event> allEvents, singleEvent;
        singleEvent = tableView.getSelectionModel().getSelectedItems();
        for (int i = 0; i < singleEvent.size(); i++) {
            admin.editEvent(eev, eventStringCellEditEvent.getNewValue(), "title");
        }
    }

    public void categoryEdit(TableColumn.CellEditEvent<Event, String> eventStringCellEditEvent) {
        Event evv = tableView.getSelectionModel().getSelectedItem();
        evv.setECategory(eventStringCellEditEvent.getNewValue());
        ObservableList<Event> allEvents, singleEvent;
        singleEvent = tableView.getSelectionModel().getSelectedItems();
        for (int i = 0; i < singleEvent.size(); i++) {
            admin.editEvent(evv, eventStringCellEditEvent.getNewValue(), "category");
        }
    }

    public void descriotionEdit(TableColumn.CellEditEvent<Event, String> eventStringCellEditEvent) {
        Event evv = tableView.getSelectionModel().getSelectedItem();
        evv.setEDescreption(eventStringCellEditEvent.getNewValue());
        ObservableList<Event> allEvents, singleEvent;
        singleEvent = tableView.getSelectionModel().getSelectedItems();
        for (int i = 0; i < singleEvent.size(); i++) {
            admin.editEvent(evv, eventStringCellEditEvent.getNewValue(), "description");
        }
    }


    public void locationEdit(TableColumn.CellEditEvent<Event, String> eventStringCellEditEvent) {
        Event evv = tableView.getSelectionModel().getSelectedItem();
        evv.setELocation(eventStringCellEditEvent.getNewValue());
        ObservableList<Event> allEvents, singleEvent;
        singleEvent = tableView.getSelectionModel().getSelectedItems();
        for (int i = 0; i < singleEvent.size(); i++) {
            admin.editEvent(evv, eventStringCellEditEvent.getNewValue(), "location");
        }
    }

    public void capacityEdit(TableColumn.CellEditEvent<Event, Integer> eventIntegerCellEditEvent) {
        Event evv = tableView.getSelectionModel().getSelectedItem();
        evv.setEticketCapacity(eventIntegerCellEditEvent.getNewValue());
        ObservableList<Event> allEvents, singleEvent;
        singleEvent = tableView.getSelectionModel().getSelectedItems();
        for (int i = 0; i < singleEvent.size(); i++) {
            admin.editEvent(evv, Integer.toString(eventIntegerCellEditEvent.getNewValue()), "capacity");
        }
    }

    public void dataEdit(TableColumn.CellEditEvent<Event, LocalDate> eventLocalDateCellEditEvent) {
        Event evv = tableView.getSelectionModel().getSelectedItem();
        evv.setEDate(eventLocalDateCellEditEvent.getNewValue());

        DateTimeFormatter formatDate = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String dateString = eventLocalDateCellEditEvent.getNewValue().format(formatDate);
        ObservableList<Event> allEvents, singleEvent;
        singleEvent = tableView.getSelectionModel().getSelectedItems();
        for (int i = 0; i < singleEvent.size(); i++) {
            admin.editEvent(evv, dateString, "date");
        }
    }

    public void timeEdit(TableColumn.CellEditEvent<Event, LocalTime> eventLocalTimeCellEditEvent) {
        Event evv = tableView.getSelectionModel().getSelectedItem();
        evv.setETime(eventLocalTimeCellEditEvent.getNewValue());

        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        String timeString = eventLocalTimeCellEditEvent.getNewValue().format(timeFormatter);
        ObservableList<Event> allEvents, singleEvent;
        singleEvent = tableView.getSelectionModel().getSelectedItems();
        for (int i = 0; i < singleEvent.size(); i++) {
            admin.editEvent(evv, timeString, "time");
        }
    }


}
