package parkinglot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class ParkingLotSystem {
    private final ArrayList<ParkingLevel> parkingLevels=new ArrayList<>();
    private final List<Ticket> tickets=Collections.synchronizedList(new ArrayList<>());
    private PricingStrategy pricingStrategy=new HourlyRate();

    public ParkingLotSystem(){
        EnumMap<VehicleType,Integer> specs=new EnumMap<>(VehicleType.class);
        specs.put(VehicleType.CAR,30);
        specs.put(VehicleType.TRUCK,10);
        specs.put(VehicleType.MOTORCYCLE,50);

        parkingLevels.add(new ParkingLevel(specs,1));
    }

    public void addLevel(Map<VehicleType,Integer> specs){
        parkingLevels.add(new ParkingLevel(specs, parkingLevels.size() + 1));
    }
    public Ticket generateTicket(Vehicle vehicle){
        for(ParkingLevel pl:parkingLevels){
            ParkingSpot parkingSpot=pl.findSpot(vehicle);
            if(parkingSpot!=null){
                Ticket ticket = new Ticket(vehicle,parkingSpot,pl);
                tickets.add(ticket);
                return ticket;
            }
        }
        return null;
    }

    public void processExitTicket(Ticket ticket){
        ticket.close(pricingStrategy);
    }

    public int getAvailableSpots(VehicleType type){
        int total = 0;
        for(ParkingLevel pl:parkingLevels){
            total += pl.getAvailableCount(type);
        }
        return total;
    }
}
