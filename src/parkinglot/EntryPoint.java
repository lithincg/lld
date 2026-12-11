package parkinglot;

public class EntryPoint {
    private final ParkingLotSystem parkingLotSystem;
    public EntryPoint(ParkingLotSystem parkingLotSystem){
        this.parkingLotSystem=parkingLotSystem;
    }

    public Ticket inbound(Vehicle vehicle){
        return parkingLotSystem.generateTicket(vehicle);
    }
}
