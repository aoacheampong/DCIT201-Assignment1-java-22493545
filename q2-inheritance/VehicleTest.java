// Name: Andy Acheampong
// Student ID: 22493545
// Question 2: Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {

            new Trotro(
                    "GR-1234-24",
                    15,
                    5.00,
                    "Madina to Legon"
            ),

            new Taxi(
                    "GW-2222-25",
                    20.00,
                    true
            ),

            new IntercityBus(
                    "GT-3333-26",
                    45,
                    30.00,
                    "STC"
            ),

            new VipBus(
                    "GP-4444-26",
                    30,
                    50.00,
                    "VIP Jeoun",
                    true
            )
        };

        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf(
                    "20 km fare: GHS %.2f%n%n",
                    vehicle.calculateFare(20)
            );
        }
    }
}