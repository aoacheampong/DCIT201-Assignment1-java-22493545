// Name: Andy Acheampong Opoku
// Student ID: 22493545
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service =
                new NotificationService();

        service.add(
                new SmsNotification(
                        "0241234567",
                        "Your lecture starts at 9 am."
                )
        );

        service.add(
                new EmailNotification(
                        "student@example.com",
                        "Your assignment has been received."
                )
        );

        service.add(
                new PushNotification(
                        "tok_1234567890",
                        "You have a new announcement."
                )
        );

        service.add(
                new SmsNotification(
                        "12345",
                        "This SMS has an invalid phone number."
                )
        );

        String longMessage =
                "This is a long SMS message that contains more than "
                + "one hundred and sixty characters. It is included "
                + "to test how the service charges for every complete "
                + "block of one hundred and sixty characters or part "
                + "of a block.";

        service.add(
                new SmsNotification(
                        "0559876543",
                        longMessage
                )
        );

        double totalCost = service.sendAll();

        System.out.printf(
                "\nTotal cost of valid notifications: GHS %.2f%n",
                totalCost
        );

        System.out.println("\nScheduling Notifications:");

        service.scheduleAll("2027-01-10 08:00");
    }
}