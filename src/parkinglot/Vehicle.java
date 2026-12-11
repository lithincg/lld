package parkinglot;

public abstract class Vehicle{
    private final VehicleType vehicleType;
    private final String numberPlate;
    protected Vehicle(VehicleType vehicleType, String numberPlate){
        this.vehicleType=vehicleType;
        this.numberPlate=numberPlate;
    }
    public VehicleType getVehicleType(){
        return this.vehicleType;
    }
    public String getNumberPlate(){
        return this.numberPlate;
    }

}