package lab2;

public class Person {
    protected String name;
    protected String surname;
    protected String birthdate; // замість Date

    public Person(String name, String surname, String birthdate) {
        this.name = name;
        this.surname = surname;
        this.birthdate = birthdate;
    }

    public String toString() {
        return "Name: " + name +
                ", Surname: " + surname +
                ", Birthdate: " + birthdate;
    }
}
