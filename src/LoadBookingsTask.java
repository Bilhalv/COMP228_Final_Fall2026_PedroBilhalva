import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;

import java.sql.SQLException;
import java.util.List;

/**
 * Runnable task that loads bookings in a background thread.
 */
public class LoadBookingsTask implements Runnable {
    private final BookingDAO bookingDAO;
    private final Label statusLabel;
    private final TableView<BookingRecord> tableView;
    private final Button bookButton;
    private final Button viewButton;

    public LoadBookingsTask(BookingDAO bookingDAO,
                            Label statusLabel,
                            TableView<BookingRecord> tableView,
                            Button bookButton,
                            Button viewButton) {
        this.bookingDAO = bookingDAO;
        this.statusLabel = statusLabel;
        this.tableView = tableView;
        this.bookButton = bookButton;
        this.viewButton = viewButton;
    }

    @Override
    public void run() {
        try {
            List<BookingRecord> bookings = bookingDAO.findAllBookings();

            Platform.runLater(() -> {
                tableView.getItems().setAll(bookings);
                statusLabel.setText("Loaded " + bookings.size() + " booking(s).");
                bookButton.setDisable(false);
                viewButton.setDisable(false);
            });
        } catch (SQLException ex) {
            Platform.runLater(() -> {
                statusLabel.setText("Database error while loading bookings: " + ex.getMessage());
                bookButton.setDisable(false);
                viewButton.setDisable(false);
            });
        } catch (Exception ex) {
            Platform.runLater(() -> {
                statusLabel.setText("Unexpected error while loading bookings: " + ex.getMessage());
                bookButton.setDisable(false);
                viewButton.setDisable(false);
            });
        }
    }
}
