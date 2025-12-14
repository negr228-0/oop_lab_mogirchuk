package lab2;

public class Car {
    private String model;
    private CarType carType;
    private Person owner;

    private Service[] services = new Service[10];
    private int serviceCount = 0;

    public Car(String model, CarType carType, Person owner) {
        this.model = model;
        this.carType = carType;
        this.owner = owner;
    }

    public void addService(Service service) {
        if (serviceCount < services.length) {
            services[serviceCount++] = service;
        }
    }

    private double totalServicePrice() {
        double sum = 0;
        for (int i = 0; i < serviceCount; i++) {
            sum += services[i].getPrice();
        }
        return sum;
    }

    public String toString() {
        String result = "Model: " + model +
                "\nType: " + carType +
                "\nOwner: " + owner +
                "\nServices:\n";

        for (int i = 0; i < serviceCount; i++) {
            result += "  - " + services[i] + "\n";
        }

        result += "Total Price: " + totalServicePrice() +
                "\n---------------------------";

        return result;
    }

    public boolean equals(Car other) {
        return this.model.equals(other.model)
                && this.carType == other.carType
                && this.owner.getClass() == other.owner.getClass();
    }
}