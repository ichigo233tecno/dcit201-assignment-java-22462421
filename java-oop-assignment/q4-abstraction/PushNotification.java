/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 4 - Abstraction
 */

public class PushNotification extends Notification {
    private String appName;

    public PushNotification(String deviceToken, String message, String sender, String appName) {
        super(deviceToken, message, sender);
        this.appName = appName;
    }

    public String getAppName() {
        return appName;
    }

    @Override
    public boolean send() {
        if (getRecipient() == null || getRecipient().trim().isEmpty()) {
            System.out.println("Push failed: missing device token.");
            return false;
        }
        System.out.printf("Sending Push via %s to device %s: %s%n",
                appName, getRecipient(), getMessage());
        markSent();
        return true;
    }

    @Override
    public String getChannel() {
        return "PUSH";
    }
}
