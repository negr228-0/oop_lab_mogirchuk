package lab1;

public class Service {
    private  String serviceName;
    private  int price;
    private Date serviceDate;

    public Service() {
        this.serviceName = "";
        this.price = 0;
        this.serviceDate = new Date();
    }

    public Service(String serviceName, int price, Date serviceDate) {
        this.serviceName = serviceName;
        this.price = price;
        this.serviceDate = serviceDate;
    }

    public void PrintInfo () {
        System.out.println("Service: serviceName: %s, price: %s,".formatted(serviceName, price));
        System.out.println("serviceDate:");
        serviceDate.PrintInfo();

    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public Date getServiceDate() {
        return serviceDate;
    }

    public void setServiceDate(Date serviceDate) {
        this.serviceDate = serviceDate;
    }
}

