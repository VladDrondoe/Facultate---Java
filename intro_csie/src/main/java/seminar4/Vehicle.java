package seminar4;

public abstract class Vehicle {
    private String brand;
    private double speed;
    private int id;
    private int mileage;
    private boolean rented;

    public Vehicle(String brand, double speed,int id,int mileage,boolean rented) {
        this.brand = brand;
        this.speed = speed;
        this.id=id;
        this.mileage=mileage;
        this.rented=rented;
    }

    public String getBrand() {
        return brand;
    }

    public double getSpeed() {
        return speed;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public void move(){}

    public void rent() throws Exception{
        if(rented)
            throw new Exception();
    }

    public void returnVehicle(int drivenKm) throws Exception{
        if(rented==false)
            throw new Exception();
        else{
            mileage+=drivenKm;
            rented=false;
        }
    }

    public int getId() {
        return id;
    }

    public boolean isRented() {
        return rented;
    }

    public int getMileage() {
        return mileage;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setRented(boolean rented) {
        this.rented = rented;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public abstract boolean needsService();

    public abstract double rentalPrice(int days);
}
