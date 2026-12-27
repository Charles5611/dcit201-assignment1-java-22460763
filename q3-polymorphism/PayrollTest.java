// Name: Charles Akuffo | Student ID: 22460763 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Efua Owusu", "S001", 4000),
            new HourlyEmployee("Yaw Asante", "H002", 20, 170),
            new CommissionEmployee("Abena Darko", "C003", 2000, 15000, 0.05),
            new Intern("Kojo Appiah", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus (15%%): GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
