// Name: Andy Acheampong Opoku
// Student ID: 22493545
// Question 3: Polymorphism

public class HourlyEmployee extends Employee {

    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name,
                          String staffId,
                          double hourlyRate,
                          double hoursWorked) {

        super(name, staffId, 0.0);

        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {

        return hoursWorked;
    }

    @Override
    public double calculatePay() {

        if (hoursWorked <= 160) {

            return hourlyRate * hoursWorked;
        }

        double normalPay = hourlyRate * 160;

        double overtimePay =
                (hoursWorked - 160) * hourlyRate * 1.5;

        return normalPay + overtimePay;
    }

    @Override
    public String getRole() {

        return "Hourly";
    }
}