public class Person {

    private String firstName;
    private String lastName;
    private long id;
    private Date birthDate;

    public Person(String firstName, String lastName, long id, Date birthDate){
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
        this.birthDate = new Date(birthDate);
    }
    public Person(String firstName, String lastName, long id, int day, int month, int year){
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
        this.birthDate = new Date(day, month, year);
    }

    public Person(Person p){
        this.firstName = p.firstName;
        this.lastName = p.lastName;
        this.id = p.id;
        this.birthDate = new Date(p.birthDate);
    }

    public Person() {
        Person p1 = new Person("Yossi", "", 1, 1, 1, 2020);
    }

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public long getID(){
        return id;
    }

    public void setFirstName(String first){
        firstName = first;
    }

    public void setLastName(String lName){
        lastName = lName;
    }

    public void setID(long id){
        this.id = id;
    }

    public void setBirthDate(Date date){
        birthDate = new Date(date);
    }
    public Date getBirthDate(){
        return new Date(birthDate);
    }

    //123
    //256

    public boolean isYounger(Person p){
        Date todayDate = new Date(12, 11, 2025);
        return age(todayDate) < p.age(todayDate);
    }

    public boolean isOlder(Person p){
        return p.isYounger(this);
    }

    public double age(Date todayDate){
        double age =  (daysCount(todayDate) - daysCount(birthDate))/365.0;
        age *= 100;
        int  wholeAge = (int) age;
        return wholeAge / 100.0;
    }

    public String toString() {
        return this.firstName + " " + lastName + " was born at " + this.birthDate;
    }

    private int daysCount(Date date) {
//        11/11/2025 - 1/1/1900
        int wholeYears = date.getYear() - 1900;
        int wholeMonths = date.getMonth() - 1;
        int days = date.getDay() - 1;

        return wholeYears * 365 + wholeMonths * 30 + days;

    }
}


























