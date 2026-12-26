
// Name: Eliza Maame Yaa Dansoa Appiah
// Student ID: 22456519
// Question: 2 - Inheritance

public class IntercityBus extends Vehicle {

    private String company;

    public IntercityBus(String registrationNumber, int capacity,
                        double baseFare, String company) {

        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}
