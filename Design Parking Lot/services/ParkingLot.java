public class ParkingLot {
    PaymentService paymentService;
    ParkingService parkingService;
    ParkingLot instance;

    private ParkingLot() {
        
    }

    public ParkingLot getInstance() {
        if(instance == null) {
            instance = new ParkingLot();
        }
        return instance;
    }
    
    public ParkingLot(PaymentService paymentService, ParkingService parkingService) {
        this.paymentService = paymentService;
        this.parkingService = parkingService;
    }

    public void parkVehicle(Vehicle vehicle) {
        parkingService.park(vehicle);
    }
    
    public void unparkVehicle(Vehicle vehicle) {
        parkingService.unpark(vehicle);
        paymentService.processPayment();
    }
    
}
