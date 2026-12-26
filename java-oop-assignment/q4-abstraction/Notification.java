/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 4 - Abstraction
 */

public abstract class Notification {
    private String recipient;
    private String message;
    private String sender;
    private boolean sent;

    public Notification(String recipient, String message, String sender) {
        this.recipient = recipient;
        this.message = message;
        this.sender = sender;
        this.sent = false;
    }

    public abstract boolean send();

    public abstract String getChannel();

    protected void markSent() {
        this.sent = true;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public String getSender() {
        return sender;
    }

    public boolean isSent() {
        return sent;
    }

    public String getSummary() {
        return String.format("[%s] To: %s | From: %s | Sent: %s | Message: %s",
                getChannel(), recipient, sender, sent ? "Yes" : "No", message);
    }
}
