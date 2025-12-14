package lab2;

public class Date {
    int day;
    int mounth;
    int year;

    public Date () {
        this.day =0;
        this.mounth =0;
        this.year =0;
    }

    public Date (int day,
                 int mounth,
                 int year)    {

        this.day = day;
        this.mounth = mounth;
        this.year = year;

    }

    public void PrintInfo(){
        System.out.println("Date: %s %s %s".formatted(day, mounth, year));
    }

    int getDay() {
        return day;
    }

    void setDay(int day ) {
        this.day = day;
    }

    public int getMounth() {
        return mounth;
    }

    public void setMounth(int mounth) {
        this.mounth = mounth;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}
