package seminar4;

import java.util.Objects;

public class Car extends Vehicle {

    private int doorsNumber;
    public Car(String brand, double speed,int id,int mileage,boolean rented,int DoorsNumber) {
        super(brand, speed,id,mileage,rented);
        this.doorsNumber=DoorsNumber;
    }

    public void sound(){
        System.out.println("Brrt Brrt");
    }

    @Override
    public String toString() {
        return "Car{" +
                "doorsNumber=" + doorsNumber +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return doorsNumber == car.doorsNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(doorsNumber);
    }

    @Override
    public void move() {
        System.out.println("Car drives");
    }

    @Override
    public boolean needsService() {
        if(this.getMileage()>10000){
            this.setMileage(this.getMileage()-10000);
            return true;
        }
        return false;
    }

    @Override
    public double rentalPrice(int days) {
        if(doorsNumber>=4)
        return 50*days+0.1*50*days;
        else
            return 50*days;
    }
}
