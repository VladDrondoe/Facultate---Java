package seminar4;

public class Motorcycle extends Vehicle{
    private String model;

    public Motorcycle(String brand, double speed,int id,int mileage,boolean rented,String model) {
        super(brand, speed,id,mileage,rented);
        this.model=model;
    }

    public void sunet(){
        System.out.println("Vroom vroom");
    }

    @Override
    public String toString() {
        return "Motorcycle{" +
                "model='" + model + '\'' +
                '}';
    }

    @Override
    public void move() {
        System.out.println("Motorcycle drives");
    }

    @Override
    public boolean needsService() {
        if(this.getMileage()>6000){
            this.setMileage(this.getMileage()-6000);
            return true;
        }
        return false;
    }

    @Override
    public double rentalPrice(int days) {
        return 30*days;
    }
}
