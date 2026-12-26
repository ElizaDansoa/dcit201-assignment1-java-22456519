
// Name: Eliza Maame Yaa Dansoa Appiah
// Student ID: 22456519
// Question: 3 - Polymorphism

public class Payroll {

    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Calculates a 10% bonus
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // Calculates a bonus using a given percentage
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    // Describes each employee based on their type
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return hourly.getName() + " worked "
                    + hourly.getHoursWorked() + " hours.";

        } else if (e instanceof CommissionEmployee commission) {
            return commission.getName() + " made sales of GHS "
                    + String.format("%.2f", commission.getSalesTotal()) + ".";

        } else if (e instanceof Intern) {
            return e.getName() + " is on a fixed stipend of GHS 1,200.";

        } else {
            return e.getName() + " is a salaried employee.";
        }
    }
}
