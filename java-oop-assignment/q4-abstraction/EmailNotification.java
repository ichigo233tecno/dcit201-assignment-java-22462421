/*
 * Name: Your Name
 * Student ID: Your Student ID
 * Question: Question 4 - Abstraction
 */

public class EmailNotification extends Notification implements Schedulable {
    private String subject;
    private String scheduledTime;
    private boolean scheduled;

    public EmailNotification(String emailAddress, String subject, String message, String sender) {
        super(emailAddress, message, sender);
        this.subject = subject;
        this.scheduled = false;
        this.scheduledTime = null;
    }

    public String getSubject() {
        return subject;
    }

    @Override
    public boolean send() {
        if (getRecipient() == null || !getRecipient().contains("@")) {
            System.out.println("Email failed: invalid email address " + getRecipient());
            return false;
        }
        System.out.printf("Sending Email to %s | Subject: %s | Body: %s%n",
                getRecipient(), subject, getMessage());
        markSent();
        return true;
    }

    @Override
    public String getChannel() {
        return "EMAIL";
    }

    @Override
    public void schedule(String dateTime) {
        this.scheduledTime = dateTime;
        this.scheduled = true;
        System.out.println("Email scheduled for " + dateTime + " to " + getRecipient());
    }

    @Override
    public void cancelSchedule() {
        this.scheduled = false;
        this.scheduledTime = null;
        System.out.println("Email schedule cancelled for " + getRecipient());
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
