import java.util.List;
import java.util.ArrayList;
import models.*;

public class ParkingService {
    List<Spot> spots;

    public ParkingService() {
        spots = new ArrayList<>();
    }

    public synchronized void addSpot(Spot spot) {
        spots.add(spot);
    }

    public synchronized void removeSpot(Spot spot) {
        spots.remove(spot);
    }

    public synchronized Spot findAvailableSpot(Vehicle vehicle) {
        for(Spot spot : spots) {
            if(spot.isAvailable() && spot.vehicleType(vehicle.getVehicleType())) {
                return spot;
            }
        }
        return null;
    }

    public synchronized void parkVehicle(Vehicle vehicle) {
        Spot spot = findAvailableSpot(vehicle);
        if(spot != null) {
            spot.park(vehicle);
        } else {
            throw new IllegalStateException("No available spot for the vehicle");
        }
    }

    public synchronized void unparkVehicle(Vehicle vehicle) {
        for(Spot spot : spots) {
            if(spot.getParkedVehicle() != null && spot.getParkedVehicle().equals(vehicle)) {
                spot.unpark();
                return;
            }
        }
        throw new IllegalStateException("Vehicle not found in any spot");
    }
}
