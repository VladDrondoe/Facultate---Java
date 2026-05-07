package seminar4;

public class Truck extends Vehicle{

    private boolean hasSleepingCompartment;

    public Truck(String brand, double speed,int id,int mileage,boolean rented,boolean hasSleepingCompartment) {
        super(brand, speed,id,mileage,rented);
        this.hasSleepingCompartment=hasSleepingCompartment;
    }

    public void sound(){
        System.out.println("prr prr");
    }

    @Override
    public String toString() {
        return "Truck{" +
                "hasSleepingCompartment=" + hasSleepingCompartment +
                '}';
    }

    @Override
    public void move() {
        System.out.println("Truck drives");
    }

    @Override
    public boolean needsService() {
        if(this.getMileage()>15000){
            this.setMileage(this.getMileage()-15000);
            return true;
        }
        return false;
    }

    @Override
    public double rentalPrice(int days) {
        return 80*days;
    }
}
