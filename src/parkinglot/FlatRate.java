package parkinglot;

public class FlatRate extends PricingStrategy {
    public double rate;

    public void setRate(double rate){
        this.rate=rate;
    }
    @Override
    public double finalPrice(int minutes,VehicleType vehicleType) {
        return rate*vehicleTax(vehicleType);
    }
}
