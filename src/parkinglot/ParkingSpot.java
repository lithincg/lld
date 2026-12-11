package parkinglot;

public class ParkingSpot{
    private boolean status=false;
    private final String spotId;
    private final VehicleType vehicleType;
    private String licensePlate=null;
    public ParkingSpot(String spotId,VehicleType vehicleType){
        this.spotId=spotId;
        this.vehicleType=vehicleType;
    }
    public boolean setLicensePlate(String licensePlate){
        if(this.licensePlate==null) {
            this.licensePlate=licensePlate;
            return true;
        }else
            return false;
    }
    public void setOccupied(){
        status=true;
    }
    public void setVacant(){
        status=false;
        this.licensePlate = null;

    }
    public boolean getStatus(){
        return this.status;
    }
    public String getSpotId(){
        return spotId;
    }
    public VehicleType getVehicleType(){
        return vehicleType;
    }

}