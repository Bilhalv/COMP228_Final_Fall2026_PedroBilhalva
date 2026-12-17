import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles JDBC operations using PreparedStatement and try-with-resources.
 */
public class BookingDAO {

    private static final String UPSERT_CUSTOMER_SQL =
            "INSERT INTO customer (customer_id, name, phone_number) " +
            "VALUES (?, ?, ?) " +
            "ON DUPLICATE KEY UPDATE name = VALUES(name), phone_number = VALUES(phone_number)";

    private static final String UPSERT_VEHICLE_SQL =
            "INSERT INTO vehicle (vehicle_registration, vehicle_model) " +
            "VALUES (?, ?) " +
            "ON DUPLICATE KEY UPDATE vehicle_model = VALUES(vehicle_model)";

    private static final String INSERT_BOOKING_SQL =
            "INSERT INTO service_booking (customer_id, vehicle_registration, service_type, appointment_date, appointment_time) " +
            "VALUES (?, ?, ?, ?, ?)";

    private static final String SELECT_BOOKINGS_SQL =
            "SELECT sb.booking_id, sb.customer_id, c.name, c.phone_number, " +
            "       sb.vehicle_registration, v.vehicle_model, " +
            "       sb.service_type, sb.appointment_date, sb.appointment_time " +
            "FROM service_booking sb " +
            "JOIN customer c ON sb.customer_id = c.customer_id " +
            "JOIN vehicle v ON sb.vehicle_registration = v.vehicle_registration " +
            "ORDER BY sb.booking_id DESC";

    public void insertBooking(BookingRecord record) throws SQLException {
        try (Connection connection = Database.getConnection()) {
            connection.setAutoCommit(false);

            try (PreparedStatement customerStatement = connection.prepareStatement(UPSERT_CUSTOMER_SQL);
                 PreparedStatement vehicleStatement = connection.prepareStatement(UPSERT_VEHICLE_SQL);
                 PreparedStatement bookingStatement = connection.prepareStatement(INSERT_BOOKING_SQL)) {

                customerStatement.setString(1, record.getCustomerId());
                customerStatement.setString(2, record.getCustomerName());
                customerStatement.setString(3, record.getPhoneNumber());
                customerStatement.executeUpdate();

                vehicleStatement.setString(1, record.getVehicleRegistration());
                vehicleStatement.setString(2, record.getVehicleModel());
                vehicleStatement.executeUpdate();

                bookingStatement.setString(1, record.getCustomerId());
                bookingStatement.setString(2, record.getVehicleRegistration());
                bookingStatement.setString(3, record.getServiceType());
                bookingStatement.setDate(4, Date.valueOf(record.getAppointmentDate()));
                bookingStatement.setString(5, record.getAppointmentTime());
                bookingStatement.executeUpdate();

                connection.commit();
            } catch (SQLException ex) {
                connection.rollback();
                throw ex;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }

    public List<BookingRecord> findAllBookings() throws SQLException {
        List<BookingRecord> bookings = new ArrayList<>();

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(SELECT_BOOKINGS_SQL);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                BookingRecord record = new BookingRecord(
                        resultSet.getInt("booking_id"),
                        resultSet.getString("customer_id"),
                        resultSet.getString("name"),
                        resultSet.getString("phone_number"),
                        resultSet.getString("vehicle_registration"),
                        resultSet.getString("vehicle_model"),
                        resultSet.getString("service_type"),
                        resultSet.getDate("appointment_date").toLocalDate(),
                        resultSet.getString("appointment_time")
                );
                bookings.add(record);
            }
        }

        return bookings;
    }
}
