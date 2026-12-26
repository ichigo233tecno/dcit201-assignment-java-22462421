/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 4 - Abstraction
 */

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> queue;

    public NotificationService() {
        this.queue = new ArrayList<>();
    }

    public void addNotification(Notification notification) {
        if (notification != null) {
            queue.add(notification);
        }
    }

    public void sendAll() {
        System.out.println("--- Dispatching Notifications ---");
        int sentCount = 0;
        for (Notification n : queue) {
            if (n.send()) {
                sentCount++;
            }
        }
        System.out.printf("Sent %d of %d notification(s).%n", sentCount, queue.size());
    }

    public void printScheduled() {
        System.out.println("--- Scheduled Notifications ---");
        for (Notification n : queue) {
            if (n instanceof Schedulable) {
                Schedulable s = (Schedulable) n;
                if (s.isScheduled()) {
                    System.out.printf("[%s] To: %s | Time: %s%n",
                            n.getChannel(), n.getRecipient(), s.getScheduledTime());
                }
            }
        }
    }
}
