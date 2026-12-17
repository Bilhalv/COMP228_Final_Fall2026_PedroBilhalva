import java.time.LocalDate;

public class ServiceBooking {
    private int bookingId;
    private String customerId;
    private String vehicleRegistration;
    private String serviceType;
    private LocalDate appointmentDate;
    private String appointmentTime;

    public ServiceBooking() {
    }

    public ServiceBooking(int bookingId, String customerId, String vehicleRegistration,
                          String serviceType, LocalDate appointmentDate, String appointmentTime) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.vehicleRegistration = vehicleRegistration;
        this.serviceType = serviceType;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
    }

    public ServiceBooking(String customerId, String vehicleRegistration,
                          String serviceType, LocalDate appointmentDate, String appointmentTime) {
        this(0, customerId, vehicleRegistration, serviceType, appointmentDate, appointmentTime);
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getVehicleRegistration() {
        return vehicleRegistration;
    }

    public void setVehicleRegistration(String vehicleRegistration) {
        this.vehicleRegistration = vehicleRegistration;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(String appointmentTime) {
        this.appointmentTime = appointmentTime;
    }
}
