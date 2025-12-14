package lab2;

public class Service {
    private String serviceName;
    private double price;
    private String serviceDate;

    public Service(String serviceName, double price, String serviceDate) {
        this.serviceName = serviceName;
        this.price = price;
        this.serviceDate = serviceDate;
    }

    public double getPrice() {
        return price;
    }

    public String toString() {
        return serviceName + " | " + price + " | " + serviceDate;
    }
}