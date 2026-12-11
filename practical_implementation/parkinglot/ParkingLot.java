package practical_implementation.parkinglot;

import java.time.LocalDateTime;
import java.util.List;

public class ParkingLot {
    private List<ParkingSpot> spots;
    private FeeCalculator feeCalculator=new FeeCalculator();

    public ParkingLot(List<ParkingSpot> spots){
        this.spots=spots;
    }

    public ParkingSpot findAvailableSpot(Vehicle vehicle){
        for(ParkingSpot it: spots){
           if(vehicle.getVehicleType().toString().equals(it.getSpotType().toString())&& it.isAvailable()){
               return it;
           }
        }
        return null;
    }

    public ParkingTicket parkVehicle(Vehicle vehicle){
        ParkingSpot spot=findAvailableSpot(vehicle);
        if(spot==null){
            throw new RuntimeException("No available spot to park the vehicle.");
        }
        spot.parkVehicle(vehicle);
        ParkingTicket ticket=new ParkingTicket(LocalDateTime.now(),vehicle,spot);
        return ticket;
    }

    public double unParkVehicle(ParkingTicket ticket,int hours){
        if (ticket == null) {
            throw new IllegalArgumentException("Parking ticket cannot be null.");
        }
        if (ticket.getExitTime() != null) {
            throw new IllegalStateException("Vehicle has already exited.");
        }

        double fee = feeCalculator.calculateFee(ticket, hours);
        ticket.setExitTime(LocalDateTime.now());
        ParkingSpot spot=ticket.getParkingSpot();
        spot.removeVehicle();
        return fee;
    }
}
