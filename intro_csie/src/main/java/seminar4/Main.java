package seminar4;

public class Main {
    public static void main(String[] args) {

        Vehicle[] vehicles={new Car("Opel",200,1,250000,false,4),
        new Motorcycle("Honda",280,2,30000,true,"Hornet"),
        new Truck("Scania",120,3,500000,false,true)};
for (var veh :vehicles){
    veh.move();
}
        System.out.println();
var car2=new Car("BMW",260,5,100000,true,3);
        System.out.println(vehicles[0]==car2);

        System.out.println(car2.needsService());
    }


}
