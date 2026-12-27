package q3_polymorphism;

public class PayrollTest {
    public static void main(String[] args) {

        Employee e1 = new Employee("John", "ST001", 5000);

        Employee e2 = new HourlyEmployee(
                "Peter", "ST002", 30, 180);

        Employee e3 = new CommissionEmployee(
                "Mary", "ST003", 2000, 10000, 0.05);

        Employee e4 = new Intern("David", "ST004");

        Employee[] staff = {e1, e2, e3, e4};

        System.out.println("===== STAFF PAYROLL =====");

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println("----------------------");
        }

        System.out.println("\nTotal Payroll: GHS "
                + Payroll.totalPayroll(staff));

        System.out.println("\n===== BONUS CALCULATION =====");

        System.out.println("10% Bonus for John: GHS "
                + Payroll.calculateBonus(e1));

        System.out.println("15% Bonus for John: GHS "
                + Payroll.calculateBonus(e1, 15));

        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}