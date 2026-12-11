package parkinglot;

public class HourlyRate extends PricingStrategy {

    @Override
    public double finalPrice(int minutes, VehicleType vehicleType) {
        int hours=minutes/60;
        if(hours==0)return 0;
        if(hours==1){
            return 15.0 + this.vehicleTax(vehicleType);
        }
        else if(hours>6){
            return 100.0 + this.vehicleTax(vehicleType);
        }
        else {
            return 12.5* hours+ this.vehicleTax(vehicleType);
        }
    }
}
