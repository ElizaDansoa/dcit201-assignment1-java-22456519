
// Name: Eliza Maame Yaa Dansoa Appiah
// Student ID: 22456519
// Question: 4 - Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Create an SMS notification
        Notification sms = new SmsNotification(
                "0241234567",
                "Your examination timetable is now available.");

        // Create a long SMS notification
        Notification longSms = new SmsNotification(
                "0559876543",
                "This is a long notification message sent to students. "
                + "Please check your examination timetable and prepare "
                + "for all your upcoming examinations. "
                + "Make sure you arrive at the examination hall early.");

        // Create an Email notification
        Notification email = new EmailNotification(
                "student@gmail.com",
                "Your registration has been confirmed.");

        // Create a Push notification
        Notification push = new PushNotification(
                "tok_1234567890",
                "You have received a new faculty announcement.");

        // Create an invalid notification
        Notification invalidSms = new SmsNotification(
                "123456",
                "This message has an invalid phone number.");

        // Add notifications to the service
        service.add(sms);
        service.add(longSms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);

        // Send all notifications
        System.out.println("NOTIFICATION RESULTS");
        System.out.println("==============================");

        double totalCost = service.sendAll();

        // Display total cost
        System.out.printf("%nTotal Notification Cost: GHS %.2f%n",
                totalCost);

        // Schedule valid notifications
        System.out.println("\nSCHEDULING RESULTS");
        System.out.println("==============================");

        service.scheduleAll("2026-12-28 09:00");
        
    }
}