package practical_implementation.parkinglot;

import java.time.LocalDateTime;

public class ParkingTicket {
    private String ticketId;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private Vehicle vehicle;
    private ParkingSpot parkingSpot;

    private static int counter=0;

    public ParkingTicket(LocalDateTime entryTime,Vehicle vehicle,ParkingSpot parkingSpot){
        if(entryTime==null || vehicle==null || parkingSpot==null){
            throw new IllegalArgumentException("Entry time, vehicle, and parking spot cannot be null.");
        }
        this.ticketId="TICKET-"+(++counter);
        this.entryTime=entryTime;
        this.vehicle=vehicle;
        this.parkingSpot=parkingSpot;
    }

    public String getTicketId() {
        return ticketId;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setExitTime(LocalDateTime exitTime){
        this.exitTime=exitTime;
    }

    @Override
    public String toString() {
        return "ParkingTicket{" +
                "entryTime=" + entryTime +
                ", ticketId='" + ticketId + '\'' +
                ", exitTime=" + exitTime +
                ", vehicle=" + vehicle +
                ", parkingSpot=" + parkingSpot +
                '}';
    }
}
