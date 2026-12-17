import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;

import java.sql.SQLException;
import java.util.List;

/**
 * Runnable task that inserts a booking in a background thread.
 */
public class SaveBookingTask implements Runnable {
    private final BookingDAO bookingDAO;
    private final BookingRecord record;
    private final Label statusLabel;
    private final TableView<BookingRecord> tableView;
    private final Button bookButton;
    private final Button viewButton;
    private final Runnable clearFormAction;

    public SaveBookingTask(BookingDAO bookingDAO,
                           BookingRecord record,
                           Label statusLabel,
                           TableView<BookingRecord> tableView,
                           Button bookButton,
                           Button viewButton,
                           Runnable clearFormAction) {
        this.bookingDAO = bookingDAO;
        this.record = record;
        this.statusLabel = statusLabel;
        this.tableView = tableView;
        this.bookButton = bookButton;
        this.viewButton = viewButton;
        this.clearFormAction = clearFormAction;
    }

    @Override
    public void run() {
        try {
            bookingDAO.insertBooking(record);
            List<BookingRecord> bookings = bookingDAO.findAllBookings();

            Platform.runLater(() -> {
                tableView.getItems().setAll(bookings);
                statusLabel.setText("Booking saved successfully.");
                clearFormAction.run();
                bookButton.setDisable(false);
                viewButton.setDisable(false);
            });
        } catch (SQLException ex) {
            Platform.runLater(() -> {
                statusLabel.setText("Database error while saving booking: " + ex.getMessage());
                bookButton.setDisable(false);
                viewButton.setDisable(false);
            });
        } catch (Exception ex) {
            Platform.runLater(() -> {
                statusLabel.setText("Unexpected error while saving booking: " + ex.getMessage());
                bookButton.setDisable(false);
                viewButton.setDisable(false);
            });
        }
    }
}
