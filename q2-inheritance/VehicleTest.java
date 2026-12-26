
// Name: Eliza Maame Yaa Dansoa Appiah
// Student ID: 22456519
// Question: 2 - Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        // Create an array containing one of each vehicle type
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GR-5678-24", 18, 5.00, "Madina - Accra"),
            new Taxi("GR-9012-24", 10.00, true),
            new IntercityBus("GR-3456-24", 50, 15.00, "STC"),
            new VipBus("GR-7890-24", 40, 20.00, "VIP Jeoun", true)
        };

        // Display details and fares for a 20 km trip
        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));

            System.out.println("--------------------------------");
        }
    }
}
