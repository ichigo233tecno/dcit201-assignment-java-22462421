/*
 * Name: Chris Mawuko Tuffour
 * Student ID: 22462421
 * Question: Question 4 - Abstraction
 */

public class NotificationTest {
    public static void main(String[] args) {
        System.out.println("=== Q4: Notification Abstraction Test ===");

        SmsNotification sms = new SmsNotification("+233241234567", "Your MoMo deposit of GHS 200.00 was received.", "MoMoAlerts");
        EmailNotification email = new EmailNotification("student@ug.edu.gh", "Assignment Reminder", "Your OOP lab is due Friday.", "CoursePortal");
        PushNotification push = new PushNotification("DEV-TOKEN-9941", "New grade posted in CSCD 205.", "LMS", "UniApp");

        sms.schedule("2026-12-23 09:00");
        email.schedule("2026-12-24 08:00");
        email.cancelSchedule();

        NotificationService service = new NotificationService();
        service.addNotification(sms);
        service.addNotification(email);
        service.addNotification(push);

        service.printScheduled();
        service.sendAll();

        System.out.println("\nDelivery Summary:");
        System.out.println("  " + sms.getSummary());
        System.out.println("  " + email.getSummary());
        System.out.println("  " + push.getSummary());
    }
}
