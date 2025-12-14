package lab2;

public class Owner extends Person {
    private String driverLicenseNumber;
    private String contactNumber;

    public Owner(String name, String surname, String birthdate,
                 String driverLicenseNumber, String contactNumber) {
        super(name, surname, birthdate);
        this.driverLicenseNumber = driverLicenseNumber;
        this.contactNumber = contactNumber;
    }

    public String toString() {
        return super.toString() +
                ", Driver License Number: " + driverLicenseNumber +
                ", Contact: " + contactNumber;
    }
}