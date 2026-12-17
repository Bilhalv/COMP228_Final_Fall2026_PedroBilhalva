import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.regex.Pattern;

public class MainApp extends Application {

    private static final Pattern PHONE_PATTERN = Pattern.compile("^[0-9+()\\-\\s]{7,20}$");
    private static final Pattern REGISTRATION_PATTERN = Pattern.compile("^[A-Za-z0-9\\- ]{2,20}$");
    private static final Pattern TIME_PATTERN = Pattern.compile("^([01]\\d|2[0-3]):[0-5]\\d$");

    private final BookingDAO bookingDAO = new BookingDAO();

    private final TextField customerIdField = new TextField();
    private final TextField customerNameField = new TextField();
    private final TextField phoneNumberField = new TextField();
    private final TextField vehicleRegistrationField = new TextField();
    private final TextField vehicleModelField = new TextField();
    private final ComboBox<String> serviceTypeComboBox = new ComboBox<>();
    private final DatePicker appointmentDatePicker = new DatePicker();
    private final TextField appointmentTimeField = new TextField();
    private final TableView<BookingRecord> bookingsTable = new TableView<>();
    private final Label statusLabel = new Label("Ready.");
    private final Button bookServiceButton = new Button("Book Service");
    private final Button viewBookingsButton = new Button("View Bookings");

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(32));
        root.setTop(createHeader());
        root.setCenter(createForm());
        root.setBottom(createBottomSection());

        configureTable();

        bookServiceButton.setOnAction(event -> handleBookService());
        viewBookingsButton.setOnAction(event -> handleViewBookings());

        Scene scene = new Scene(root, 1100, 700);
        stage.setTitle("Vehicle Service Booking System");
        stage.setScene(scene);
        stage.show();
    }

    private Label createHeader() {
        Label titleLabel = new Label("Vehicle Service Booking System");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        BorderPane.setMargin(titleLabel, new Insets(0, 0, 16, 0));
        return titleLabel;
    }

    private GridPane createForm() {
        GridPane formGrid = new GridPane();
        formGrid.setHgap(12);
        formGrid.setVgap(10);
        formGrid.setPadding(new Insets(10));

        serviceTypeComboBox.getItems().addAll(
                "Oil Change",
                "Tire Service",
                "Brake Inspection",
                "General Maintenance"
        );
        serviceTypeComboBox.setPromptText("Select a service");

        appointmentTimeField.setPromptText("HH:mm (e.g. 14:30)");
        appointmentDatePicker.setPromptText("Select a date");

        addFormRow(formGrid, 0, "Customer ID:", customerIdField);
        addFormRow(formGrid, 1, "Customer Name:", customerNameField);
        addFormRow(formGrid, 2, "Phone Number:", phoneNumberField);
        addFormRow(formGrid, 3, "Vehicle Registration Number:", vehicleRegistrationField);
        addFormRow(formGrid, 4, "Vehicle Make and Model:", vehicleModelField);
        addFormRow(formGrid, 5, "Service Type:", serviceTypeComboBox);
        addFormRow(formGrid, 6, "Appointment Date:", appointmentDatePicker);
        addFormRow(formGrid, 7, "Appointment Time:", appointmentTimeField);

        return formGrid;
    }

    private void addFormRow(GridPane grid, int row, String labelText, javafx.scene.control.Control input) {
        Label label = new Label(labelText);
        grid.add(label, 0, row);
        grid.add(input, 1, row);
        GridPane.setHgrow(input, Priority.ALWAYS);
        if (input instanceof TextField) {
            ((TextField) input).setPrefWidth(320);
        } else if (input instanceof ComboBox) {
            ((ComboBox<?>) input).setPrefWidth(320);
        } else if (input instanceof DatePicker) {
            ((DatePicker) input).setPrefWidth(320);
        }
    }

    private VBox createBottomSection() {
        HBox buttonBox = new HBox(10, bookServiceButton, viewBookingsButton);
        buttonBox.setAlignment(Pos.CENTER_LEFT);
        buttonBox.setPadding(new Insets(10, 0, 10, 0));

        statusLabel.setWrapText(true);
        statusLabel.setStyle("-fx-text-fill: #1f4b99;");

        VBox bottomBox = new VBox(8, buttonBox, statusLabel, bookingsTable);
        bottomBox.setPadding(new Insets(10, 0, 0, 0));
        VBox.setVgrow(bookingsTable, Priority.ALWAYS);
        return bottomBox;
    }

    private void configureTable() {
        TableColumn<BookingRecord, Integer> bookingIdColumn = new TableColumn<>("Booking ID");
        bookingIdColumn.setCellValueFactory(new PropertyValueFactory<>("bookingId"));

        TableColumn<BookingRecord, String> customerIdColumn = new TableColumn<>("Customer ID");
        customerIdColumn.setCellValueFactory(new PropertyValueFactory<>("customerId"));

        TableColumn<BookingRecord, String> customerNameColumn = new TableColumn<>("Customer Name");
        customerNameColumn.setCellValueFactory(new PropertyValueFactory<>("customerName"));

        TableColumn<BookingRecord, String> phoneColumn = new TableColumn<>("Phone Number");
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));

        TableColumn<BookingRecord, String> registrationColumn = new TableColumn<>("Vehicle Registration");
        registrationColumn.setCellValueFactory(new PropertyValueFactory<>("vehicleRegistration"));

        TableColumn<BookingRecord, String> modelColumn = new TableColumn<>("Vehicle Model");
        modelColumn.setCellValueFactory(new PropertyValueFactory<>("vehicleModel"));

        TableColumn<BookingRecord, String> serviceColumn = new TableColumn<>("Service Type");
        serviceColumn.setCellValueFactory(new PropertyValueFactory<>("serviceType"));

        TableColumn<BookingRecord, LocalDate> dateColumn = new TableColumn<>("Appointment Date");
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("appointmentDate"));

        TableColumn<BookingRecord, String> timeColumn = new TableColumn<>("Appointment Time");
        timeColumn.setCellValueFactory(new PropertyValueFactory<>("appointmentTime"));

        bookingsTable.getColumns().addAll(
                bookingIdColumn,
                customerIdColumn,
                customerNameColumn,
                phoneColumn,
                registrationColumn,
                modelColumn,
                serviceColumn,
                dateColumn,
                timeColumn
        );
        bookingsTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        bookingsTable.setPrefHeight(280);
    }

    private void handleBookService() {
        String customerId = customerIdField.getText().trim();
        String customerName = customerNameField.getText().trim();
        String phoneNumber = phoneNumberField.getText().trim();
        String vehicleRegistration = vehicleRegistrationField.getText().trim();
        String vehicleModel = vehicleModelField.getText().trim();
        String serviceType = serviceTypeComboBox.getValue();
        LocalDate appointmentDate = appointmentDatePicker.getValue();
        String appointmentTime = appointmentTimeField.getText().trim();

        String validationError = validateInput(
                customerId, customerName, phoneNumber,
                vehicleRegistration, vehicleModel,
                serviceType, appointmentDate, appointmentTime
        );

        if (validationError != null) {
            statusLabel.setText(validationError);
            return;
        }

        BookingRecord record = new BookingRecord(
                customerId,
                customerName,
                phoneNumber,
                vehicleRegistration,
                vehicleModel,
                serviceType,
                appointmentDate,
                appointmentTime
        );

        setButtonsDisabled(true);
        statusLabel.setText("Saving booking...");

        // Use Runnable + Thread for background database work (required by exam).
        SaveBookingTask task = new SaveBookingTask(
                bookingDAO,
                record,
                statusLabel,
                bookingsTable,
                bookServiceButton,
                viewBookingsButton,
                this::clearForm
        );
        Thread thread = new Thread(task, "save-booking-thread");
        thread.setDaemon(true);
        thread.start();
    }

    private void handleViewBookings() {
        setButtonsDisabled(true);
        statusLabel.setText("Loading bookings...");

        // Use Runnable + Thread for background database work.
        LoadBookingsTask task = new LoadBookingsTask(
                bookingDAO,
                statusLabel,
                bookingsTable,
                bookServiceButton,
                viewBookingsButton
        );
        Thread thread = new Thread(task, "load-bookings-thread");
        thread.setDaemon(true);
        thread.start();
    }

    private String validateInput(String customerId,
                                 String customerName,
                                 String phoneNumber,
                                 String vehicleRegistration,
                                 String vehicleModel,
                                 String serviceType,
                                 LocalDate appointmentDate,
                                 String appointmentTime) {
        if (customerId.isEmpty() || customerName.isEmpty() || phoneNumber.isEmpty()
                || vehicleRegistration.isEmpty() || vehicleModel.isEmpty()) {
            return "Please fill in all required text fields.";
        }

        if (serviceType == null || serviceType.trim().isEmpty()) {
            return "Please select a service type.";
        }

        if (appointmentDate == null) {
            return "Please select an appointment date.";
        }

        if (appointmentTime == null || appointmentTime.trim().isEmpty()) {
            return "Please enter an appointment time.";
        }

        if (!TIME_PATTERN.matcher(appointmentTime).matches()) {
            return "Please enter a valid appointment time in HH:mm format (e.g. 14:30).";
        }

        if (!PHONE_PATTERN.matcher(phoneNumber).matches()) {
            return "Please enter a valid phone number (digits/spaces/+/-/(), 7-20 chars).";
        }

        if (!REGISTRATION_PATTERN.matcher(vehicleRegistration).matches()) {
            return "Please enter a valid vehicle registration (letters/numbers/-/space, 2-20 chars).";
        }

        if (appointmentDate.isBefore(LocalDate.now())) {
            return "Appointment date cannot be earlier than today.";
        }

        return null;
    }

    private void clearForm() {
        customerIdField.clear();
        customerNameField.clear();
        phoneNumberField.clear();
        vehicleRegistrationField.clear();
        vehicleModelField.clear();
        serviceTypeComboBox.setValue(null);
        appointmentDatePicker.setValue(null);
        appointmentTimeField.clear();
    }

    private void setButtonsDisabled(boolean disabled) {
        bookServiceButton.setDisable(disabled);
        viewBookingsButton.setDisable(disabled);
    }
}
