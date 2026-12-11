package parkinglot;

public class ExitPoint {

    private final ParkingLotSystem parkingLotSystem;

    public ExitPoint(ParkingLotSystem parkingLotSystem){
        this.parkingLotSystem=parkingLotSystem;
    }
    public String outbound(Ticket ticket){
        parkingLotSystem.processExitTicket(ticket);
        return "Thank you for your visit!! \n" + ticket.toString();
    }
}
