package parkinglot;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot spot;
    private final ParkingLevel level;
    private final LocalDateTime entryTime;

    private Duration duration;
    private LocalDateTime exitTime;
    private double feePaid;
    private boolean closed;

    public Ticket(Vehicle vehicle, ParkingSpot spot, ParkingLevel level) {
        this.ticketId = UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.spot = spot;
        this.level = level;
        this.entryTime = LocalDateTime.now();
    }

    public void close(PricingStrategy pricingStrategy) {
        this.exitTime = LocalDateTime.now();
        duration = Duration.between(entryTime, exitTime);
        this.feePaid = pricingStrategy.finalPrice((int) duration.toMinutes(),vehicle.getVehicleType());
        this.level.releaseSpot(this.spot);
        this.closed = true;
    }
    @Override
    public String toString(){
        return "Entry Time:"+getEntryTime()+
                "\n Exit Time:"+ getExitTime()+
                "\n Vehicle Type :" + vehicle.getVehicleType()+
                "\n License number" + vehicle.getNumberPlate()+
                "\n Parking Spot" + spot.getSpotId()+
                "\n FEE: "+ this.feePaid;
    }

    public String getTicketId() { return ticketId; }
    public Vehicle getVehicle() { return vehicle; }
    public ParkingSpot getSpot() { return spot; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime() { return exitTime; }
    public double getFeePaid() { return feePaid; }
    public boolean isClosed() { return closed; }
}