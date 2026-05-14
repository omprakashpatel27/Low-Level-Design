public class Bike implements Vehicle {
    String vehicleNumber;
    String vehicleType;

    public Bike(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = Vehicle.BIKE.name();
    }

    @Override
    public String getVehicleNumber() {
        return vehicleNumber;
    }

    @Override
    public String getVehicleType() {
        return vehicleType;
    }
    
}
