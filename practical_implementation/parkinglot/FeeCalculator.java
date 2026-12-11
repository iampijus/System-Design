package practical_implementation.parkinglot;

public class FeeCalculator {
    public double calculateFee(ParkingTicket ticket,int hoursParked){
        if(ticket==null){
            throw new IllegalArgumentException("Ticket can not be null.");
        }

        switch(ticket.getVehicle().getVehicleType()){
            case BIKE:
                return hoursParked * 5.0;
            case CAR:
                return hoursParked * 10.0;
            case TRUCK:
                return hoursParked * 15.0;
            default:
                throw new IllegalArgumentException("Unknown vehical type.");
        }
    }
}
