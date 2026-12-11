package practical_implementation.parkinglot;

public class ParkingSpot {
    private int spotId;
    private ParkingSpotType spotType;
    private Vehicle vehicle;

    public ParkingSpot(int spotId,ParkingSpotType spotType){
        this.spotId=spotId;
        this.spotType=spotType;
        this.vehicle=null;
    }

    public int getSpotId() {
        return spotId;
    }

    public ParkingSpotType getSpotType() {
        return spotType;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public boolean isAvailable(){
        return vehicle==null;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void parkVehicle(Vehicle vehicle){
        if(vehicle==null){
            throw new IllegalArgumentException("Vehicle can not be null.");
        }
        if(!isAvailable()){
            throw new IllegalStateException("Parking spot is already occupied.");
        }
        this.vehicle=vehicle;
    }

    public void removeVehicle(){
        if(isAvailable()){
            throw new IllegalStateException("Parking spot is already empty");
        }
        this.vehicle=null;
    }
}
