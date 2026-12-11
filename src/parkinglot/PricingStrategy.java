package parkinglot;

public abstract class PricingStrategy {
     public double vehicleTax(VehicleType vehicleType){
         if(vehicleType.equals(VehicleType.CAR)){
             return 1.5;
         }
         else if(vehicleType.equals(VehicleType.MOTORCYCLE)){
             return 1;
         }
         else if(vehicleType.equals(VehicleType.TRUCK)){
             return 2.5;
         }
         return 3;
     }
     public abstract double finalPrice(int minutes, VehicleType vehicleType);
}
