
package lab2;

public class Main {
    public static void main(String[] args) {

        Person p = new Person(
                "Lol", "Lol", "6.6.666"
        );

        Owner o = new Owner(
                "Lol", "Lol", "6.6.6666",
                "666", "+66666"
        );

        Dealer d = new Dealer(
                "Lol", "Lol", "6.6.6666",
                "DL-01", "AutoLOL"
        );

        Car car1 = new Car("Mazda 6", CarType.SEDAN, p);
        Car car2 = new Car("Toyota RAV4", CarType.SUV, o);
        Car car3 = new Car("BMW M4", CarType.COUPE, d);

        car1.addService(new Service("Lol1", 6666, "6.6.66666"));
        car2.addService(new Service("Lol2", 6666, "6.6.66666"));
        car3.addService(new Service("Lol3 ", 6666, "6.6.666666"));

        System.out.println(car1);
        System.out.println(car2);
        System.out.println(car3);

        System.out.println("car1 == car2: " + car1.equals(car2));
        System.out.println("car1 == car3: " + car1.equals(car2));
        System.out.println("car2 == car3: " + car2.equals(car3));
    }
}