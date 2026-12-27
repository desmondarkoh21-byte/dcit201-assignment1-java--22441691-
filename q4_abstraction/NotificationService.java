package q4_abstraction;

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    public NotificationService() {
        notifications = new ArrayList<>();
    }

    public void add(Notification notification) {
        notifications.add(notification);
    }

    public double sendAll() {

        double totalCost = 0;

        for (Notification n : notifications) {

            System.out.println(n.send());

            if (n.isValidRecipient()) {
                totalCost += n.getCost();
            }

            System.out.println("----------------------");
        }

        return totalCost;
    }

    public void scheduleAll(String dateTime) {

        System.out.println("\n===== SCHEDULED NOTIFICATIONS =====");

        for (Notification n : notifications) {

            if (n.isValidRecipient() && n instanceof Schedulable s) {

                System.out.println(s.schedule(dateTime));

            }
        }
    }
}
