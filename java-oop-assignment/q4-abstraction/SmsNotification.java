/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 4 - Abstraction
 */

public class SmsNotification extends Notification implements Schedulable {
    private String scheduledTime;
    private boolean scheduled;

    public SmsNotification(String phoneNumber, String message, String sender) {
        super(phoneNumber, message, sender);
        this.scheduled = false;
        this.scheduledTime = null;
    }

    @Override
    public boolean send() {
        if (getRecipient() == null || !getRecipient().matches("\\+?\\d{10,13}")) {
            System.out.println("SMS failed: invalid phone number " + getRecipient());
            return false;
        }
        int segments = (int) Math.ceil(getMessage().length() / 160.0);
        System.out.printf("Sending SMS (%d segment(s)) to %s: %s%n",
                Math.max(1, segments), getRecipient(), getMessage());
        markSent();
        return true;
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public void schedule(String dateTime) {
        this.scheduledTime = dateTime;
        this.scheduled = true;
        System.out.println("SMS scheduled for " + dateTime + " to " + getRecipient());
    }

    @Override
    public void cancelSchedule() {
        this.scheduled = false;
        this.scheduledTime = null;
        System.out.println("SMS schedule cancelled for " + getRecipient());
    }

    @Override
    public boolean isScheduled() {
        return scheduled;
    }

    @Override
    public String getScheduledTime() {
        return scheduledTime;
    }
}
