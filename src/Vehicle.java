public class Vehicle {
    private String vehicleRegistration;
    private String vehicleModel;

    public Vehicle() {
    }

    public Vehicle(String vehicleRegistration, String vehicleModel) {
        this.vehicleRegistration = vehicleRegistration;
        this.vehicleModel = vehicleModel;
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
}
