package q2_inheritance;

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {

            new Trotro("GR-1234-24", 15, 5.00, "Madina - Accra"),

            new Taxi("GT-5678-24", 10.00, true),

            new IntercityBus("AS-2345-24", 50, 20.00, "VIP Jeoun"),

            new VipBus("GT-9876-24", 40, 30.00, "STC", true)
        };

        for (Vehicle v : vehicles) {

            System.out.println(v.getDetails());

            System.out.println("Fare for 20 km: GH₵" +
                    String.format("%.2f", v.calculateFare(20)));

            System.out.println("-----------------------------");
        }
    }
}