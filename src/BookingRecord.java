import java.time.LocalDate;

/**
 * Display model used by the TableView.
 * It combines data from customer, vehicle, and service_booking tables.
 */
public class BookingRecord {
    private int bookingId;
    private String customerId;
    private String customerName;
    private String phoneNumber;
    private String vehicleRegistration;
    private String vehicleModel;
    private String serviceType;
    private LocalDate appointmentDate;
    private String appointmentTime;

    public BookingRecord() {
    }

    public BookingRecord(int bookingId, String customerId, String customerName, String phoneNumber,
                         String vehicleRegistration, String vehicleModel, String serviceType,
                         LocalDate appointmentDate, String appointmentTime) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.vehicleRegistration = vehicleRegistration;
        this.vehicleModel = vehicleModel;
        this.serviceType = serviceType;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
    }

    public BookingRecord(String customerId, String customerName, String phoneNumber,
                         String vehicleRegistration, String vehicleModel, String serviceType,
                         LocalDate appointmentDate, String appointmentTime) {
        this(0, customerId, customerName, phoneNumber, vehicleRegistration, vehicleModel,
                serviceType, appointmentDate, appointmentTime);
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

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getVehicleRegistration() {
        return vehicleRegistration;
    }

    public void setVehicleRegistration(String vehicleRegistration) {
        this.vehicleRegistration = vehicleRegistration;
    }

    public String getVehicleModel() {
        return vehicleModel;
    }

    public void setVehicleModel(String vehicleModel) {
        this.vehicleModel = vehicleModel;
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
