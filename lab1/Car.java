package lab1;

public class Car {
    private String model;
    private CarType carType;
    private Person owner;
    private java.util.ArrayList<Service> services;

    public Car() {
        this.model = "";
        this.carType = CarType.COUPE;
        this.owner = new Person();
        this.services = new java.util.ArrayList<>();
    }

    public Car(String model, CarType carType, Person owner, java.util.ArrayList<Service> services) {
        this.model = model;
        this.carType = carType;
        this.owner = owner;
        this.services = services;
    }

    public void addService(Service service) {
        services.add(service);
    }

    public int getTotalServicePrice() {
        int sum = 0;
        for (Service s : services) {
            sum += s.getPrice();
        }
        return sum;
    }

    public void printFullInfo() {
        System.out.println("model: " + model);
        System.out.println("carType: " + carType);
        System.out.println("owner: " + owner);
        System.out.println("Services:");
        for (Service s : services) {
            System.out.println(" - " + s);
        }
        System.out.println("Total Price : " + getTotalServicePrice());
        System.out.println("---------------------------");
    }

    public void printShortInfo() {
        System.out.println("model: " + model +
                " owner: " + owner.getName() +
                " Services: " + getTotalServicePrice());
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public CarType getCarType() {
        return carType;
    }

    public void setCarType(CarType carType) {
        this.carType = carType;
    }

    public Person getOwner() {
        return owner;
    }

    public void setOwner(Person owner) {
        this.owner = owner;
    }

    public java.util.ArrayList<Service> getServices() {
        return services;
    }

    public void setServices(java.util.ArrayList<Service> services) {
        this.services = services;
    }
}