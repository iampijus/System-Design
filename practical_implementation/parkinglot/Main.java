package practical_implementation.parkinglot;

import java.util.ArrayList;
import java.util.List;

public class Main {
    private static ParkingTicket ticket1;

    public static void main(String[] args){

        ParkingSpot spot1=new ParkingSpot(100,ParkingSpotType.BIKE);
        ParkingSpot spot2=new ParkingSpot(101,ParkingSpotType.BIKE);
        ParkingSpot spot3=new ParkingSpot(102,ParkingSpotType.CAR);
        ParkingSpot spot4=new ParkingSpot(103,ParkingSpotType.CAR);
        ParkingSpot spot5=new ParkingSpot(104,ParkingSpotType.TRUCK);

        List<ParkingSpot> spots=new ArrayList<>();
        spots.add(spot1);
        spots.add(spot2);
        spots.add(spot3);
        spots.add(spot4);
        spots.add(spot5);

        ParkingLot parkingLot=new ParkingLot(spots);

        Vehicle vehicle1=new Vehicle("WB12P2546",VehicleType.BIKE);
        Vehicle vehicle2=new Vehicle("MH13P4563",VehicleType.TRUCK);

        Vehicle vehicle3=new Vehicle("PB13P4563",VehicleType.TRUCK);


        ParkingTicket ticket1= parkingLot.parkVehicle(vehicle1);
        System.out.println(vehicle1.getVehicleNumber() + " parked with ticket "+ ticket1);

        ParkingTicket ticket2=parkingLot.parkVehicle(vehicle2);
        System.out.println(vehicle2.getVehicleNumber()+ "parked with ticket "+ticket2);

        try{
            ParkingTicket ticket3=parkingLot.parkVehicle(vehicle3);
            System.out.println(vehicle3.getVehicleNumber()+ "parked with ticket "+ticket3);
        }catch(RuntimeException e){
            System.out.println("Error: " + e.getMessage());
        }

        double fee=parkingLot.unParkVehicle(ticket1,5);
        System.out.println(ticket1.getVehicle().getVehicleNumber() + " unparked and Total fee " + fee + " Rs.");


    }
}
