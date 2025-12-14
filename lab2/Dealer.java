package lab2;

public class Dealer extends Person {
    private String dealerId;
    private String companyName;

    public Dealer(String name, String surname, String birthdate,
                  String dealerId, String companyName) {
        super(name, surname, birthdate);
        this.dealerId = dealerId;
        this.companyName = companyName;
    }

    public String toString() {
        return super.toString() +
                ", Dealer ID: " + dealerId +
                ", Company Name: " + companyName;
    }
}