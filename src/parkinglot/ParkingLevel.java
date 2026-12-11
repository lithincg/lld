package parkinglot;

import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;

public class ParkingLevel{
    private final int levelNumber;
    private final Map<VehicleType, Queue<ParkingSpot>> availableSpots = new EnumMap<>(VehicleType.class);

    public ParkingLevel(Map<VehicleType,Integer> spotCount, int levelNumber){

        this.levelNumber=levelNumber;
        for(VehicleType type:VehicleType.values()){
            availableSpots.put(type,new ConcurrentLinkedQueue<>());
            int count =spotCount.getOrDefault(type,0);

            for(int i =0;i<count;i++){
                String spotId="L"+levelNumber+"-"+type.toString().substring(0,1)+i;
                availableSpots.get(type).offer(new ParkingSpot(spotId,type));
            }
        }

    }
    public ParkingSpot findSpot(Vehicle vehicle){
        Queue<ParkingSpot> q = availableSpots.get(vehicle.getVehicleType());
        if(q == null) return null;
        ParkingSpot pS = q.poll();
        if(pS != null){
            pS.setOccupied();
            pS.setLicensePlate(vehicle.getNumberPlate());
        }
        return pS;
    }
    public void releaseSpot(ParkingSpot spot){
        spot.setVacant();
        availableSpots.get(spot.getVehicleType()).offer(spot);
    }
    public int getAvailableCount(VehicleType type){
        return availableSpots.get(type).size();
    }
    public int getLevelNumber(){
        return levelNumber;
    }
}