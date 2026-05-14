public class Car implements Vehicle {
    String vehicleNumber;
    String vehicleType;

    public Car(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = Vehicle.CAR.name();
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
