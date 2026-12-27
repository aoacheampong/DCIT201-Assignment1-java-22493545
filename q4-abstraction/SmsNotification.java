// Name: YOUR FULL NAME
// Student ID: YOUR STUDENT ID
// Question 4: Abstraction

public class SmsNotification
        extends Notification
        implements Schedulable {

    // Constructor
    public SmsNotification(String recipient, String message) {

        super(recipient, message);
    }

    // Get channel
    @Override
    public String getChannel() {

        return "SMS";
    }

    // Validate phone number
    @Override
    public boolean isValidRecipient() {

        return getRecipient() != null
                && getRecipient().matches("0\\d{9}");
    }

    // Calculate SMS cost
    @Override
    public double getCost() {

        int characters = getMessage().length();

        int units = (characters + 159) / 160;

        return units * 0.05;
    }

    // Schedule SMS
    @Override
    public String schedule(String dateTime) {

        return "SMS scheduled for "
                + dateTime
                + " to "
                + getRecipient();
    }
}