
package lab1;

public class Main {
    public static void main(String[] args) {
        Date d = new Date(6, 6, 6);
        System.out.println("__________________");
        d.PrintInfo();
        System.out.println("__________________");

        Person info = new Person("LoL", "LoL", d);
        info.printInfo();
        System.out.println("__________________");

        Date serviceDate = new Date(6, 6, 6);
        Service serviceInfo = new Service("LoL", 6, serviceDate);
        serviceInfo.PrintInfo();
        System.out.println("__________________");

        Person owner = new Person("LoL", "LoL", new Date(15, 5, 1990));

        Car car = new Car();
        car.setModel("Toyota Camry");
        car.setCarType(CarType.SEDAN);
        car.setOwner(owner);

        Date date1 = new Date(6, 6, 6);
        Service s1 = new Service("LoL LoL1", 666, date1);

        Date date2 = new Date(6, 6, 6);
        Service s2 = new Service("LoL LoL2", 6666, date2);

        car.addService(s1);
        car.addService(s2);

        System.out.println("=== Short Information ===");
        car.printShortInfo();

        System.out.println("\n=== All Information ===");
        car.printFullInfo();
    }
}