package q4_abstraction;

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        Notification sms = new SmsNotification(
                "0241234567",
                "Your examination timetable is now available."
        );

        Notification email = new EmailNotification(
                "student@gmail.com",
                "Your assignment submission deadline is approaching."
        );

        Notification push = new PushNotification(
                "tok_1234567890",
                "You have received a new faculty announcement."
        );

        Notification invalidSms = new SmsNotification(
                "12345",
                "This is an invalid notification."
        );

        String longMessage =
                "Dear student, please be informed that the faculty "
                + "has scheduled an important academic meeting. "
                + "All students are expected to attend this meeting "
                + "because important academic information will be shared.";

        Notification longSms = new SmsNotification(
                "0551234567",
                longMessage
        );

        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);
        service.add(longSms);

        System.out.println("===== ALL NOTIFICATIONS =====");

        double totalCost = service.sendAll();

        System.out.println("\nTotal Notification Cost: GHS " + totalCost);

        service.scheduleAll("2026-12-28 09:00");
    }
}

