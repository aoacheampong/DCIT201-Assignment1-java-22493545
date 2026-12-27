// Name: Andy Acheampong Opoku
// Student ID: 22493545
// Question 3: Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {

            new Employee(
                    "Akosua",
                    "ST001",
                    5000
            ),

            new HourlyEmployee(
                    "Yaw",
                    "ST002",
                    25,
                    170
            ),

            new CommissionEmployee(
                    "Esi",
                    "ST003",
                    2000,
                    10000,
                    0.05
            ),

            new Intern(
                    "Kofi",
                    "ST004"
            )
        };

        for (Employee employee : staff) {

            System.out.println(employee);
        }

        System.out.printf(
                "\nTotal payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff)
        );

        System.out.printf(
                "Default bonus for Akosua: GHS %.2f%n",
                Payroll.calculateBonus(staff[0])
        );

        System.out.printf(
                "20%% bonus for Akosua: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 20)
        );

        System.out.println("\nEmployee Descriptions:");

        for (Employee employee : staff) {

            System.out.println(Payroll.describe(employee));
        }
    }
}