
// Name: Eliza Maame Yaa Dansoa Appiah
// Student ID: 22456519
// Question: 3 - Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        // Create one of each employee type
        Employee[] staff = {
            new Employee("Ama Mensah", "ST001", 5000.00),

            new HourlyEmployee("Kofi Asare", "ST002",
                    20.00, 180),

            new CommissionEmployee("Abena Owusu", "ST003",
                    2000.00, 10000.00, 0.05),

            new Intern("Yaw Boateng", "ST004")
        };

        // Print employee details and pay
        System.out.println("STAFF PAYROLL");
        System.out.println("==============================");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        // Display total payroll
        System.out.println("\nTotal Payroll: GHS "
                + String.format("%.2f", Payroll.totalPayroll(staff)));

        // Test both bonus methods using the salaried employee
        System.out.println("\nBONUS CALCULATIONS");

        System.out.println("10% Bonus: GHS "
                + String.format("%.2f",
                        Payroll.calculateBonus(staff[0])));

        System.out.println("15% Bonus: GHS "
                + String.format("%.2f",
                        Payroll.calculateBonus(staff[0], 15)));

        // Describe every employee
        System.out.println("\nEMPLOYEE DESCRIPTIONS");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}