# DCIT 201 Assignment 1
## Object-Oriented Programming Principles in Java

Full Name: Andy Acheampong

Student ID: 22493545

GitHub Repository: https://github.com/aoacheampong/DCIT201-Assignment1-java-22493545.git


# QUESTION 1: ENCAPSULATION

### How to run

Open the q1-encapsulation folder.

Compile:

javac *.java

Run:

java WalletTest

### Why is there no setBalance() and no getPin()?

There is no setBalance() because the balance should only change through
the deposit(), withdraw() and transfer() methods.

There is no getPin() because the PIN is private and should not be
accessible from outside the class.

If balance were public, other classes could change it directly without
following the wallet rules. This could cause incorrect balances.

### Program Output

Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer to Kojo: true
Withdrawal above balance: false
Withdrawal that breaks daily limit: false
PIN change: true
Use new PIN: true
Invalid phone caught: Phone number must be 10 digits and start with 0.

Final wallets:
Ama Mensah (024****567): GHS 2400.00
Kojo Asare (055****543): GHS 1000.00
Ama transactions: 4
Kojo transactions: 1

# QUESTION 2: INHERITANCE

### Class Hierarchy

Vehicle
|
|---- Trotro
|
|---- Taxi
|
|---- IntercityBus
       |
       |---- VipBus

### How to run

Open the q2-inheritance folder.

Compile:

javac *.java

Run:

java VehicleTest

### Why can't Taxi override getRegistrationNumber()?

The getRegistrationNumber() method is declared final in Vehicle.

In Java, a final method cannot be overridden by a subclass.

When I tried overriding it in Taxi, the compiler produced an error
because final methods cannot be overridden.


### Program Output

Reg: GR-1234-24 | Capacity: 15 | Route: Madina to Legon
20 km fare: GHS 21.00

Reg: GW-2222-25 | Capacity: 4 | A/C: Yes
20 km fare: GHS 60.00

Reg: GT-3333-26 | Capacity: 45 | Company: STC
20 km fare: GHS 60.00

Reg: GP-4444-26 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
20 km fare: GHS 120.00


# QUESTION 3: POLYMORPHISM

### How to run

Open the q3-polymorphism folder.

Compile:

javac *.java

Run:

java PayrollTest

### Compile-time Polymorphism

Compile-time polymorphism is demonstrated through method overloading.

The calculateBonus() method has two versions.

One calculates a default bonus of 10%, while the other accepts
a percentage provided by the user.

### Run-time Polymorphism

Run-time polymorphism is demonstrated through method overriding.

The different employee classes override calculatePay() and getRole().

Each employee object calculates its own pay depending on its class.

### Why does each employee print the correct role?

Each employee is stored inside an Employee[] array.

Although the array type is Employee, Java uses the actual object type
to decide which overridden method should run.

This allows each employee to display the correct role.

### Program Output

ID: ST001 | Name: Akosua | Role: Salaried | Pay: GHS 5000.00
ID: ST002 | Name: Yaw | Role: Hourly | Pay: GHS 4375.00
ID: ST003 | Name: Esi | Role: Commission | Pay: GHS 2500.00
ID: ST004 | Name: Kofi | Role: Intern | Pay: GHS 1200.00

Total payroll: GHS 13075.00
Default bonus for Akosua: GHS 500.00
20% bonus for Akosua: GHS 1000.00

Descriptions:
Akosua receives a fixed amount.
Yaw worked 170.0 hours.
Esi made sales of GHS 10000.00.
Kofi receives a fixed amount.

# QUESTION 4: ABSTRACTION

### How to run

Open the q4-abstraction folder.

Compile:

javac *.java

Run:

java NotificationTest

### Why is Notification an abstract class?

Notification is abstract because it provides common features shared
by all notification types.

However, each notification type has different ways of validating
recipients, calculating costs and identifying its channel.

An abstract class cannot be instantiated directly.

### Why is Schedulable an interface?

Schedulable is an interface because it describes the ability to
schedule notifications.

SMS and Email notifications can be scheduled, while Push
notifications cannot.

### Compiler Error

Trying to create an object directly from Notification produces
a compiler error because Notification is an abstract class.

Paste your actual compiler error here.

### Program Output

SMS to 0241234567: "Your lecture starts at 9 am." | Cost: GHS 0.05
Email to student@example.com: "Your assignment has been recei..." | Cost: GHS 0.00
Push notification to tok_1234567890: "You have a new announcement." | Cost: GHS 0.00
FAILED: Invalid recipient for SMS.
SMS to 0559876543: "This is a long SMS message tha..." | Cost: GHS 0.10

Total cost of valid notifications: GHS 0.15

Scheduling:
SMS scheduled for 2027-01-10 08:00 to 0241234567
Email scheduled for 2027-01-10 08:00 to student@example.com
SMS scheduled for 2027-01-10 08:00 to 0559876543

# AI TOOL STATEMENT

I used ChatGPT to help understand the assignment requirements and also check my code if there was any error in my codes.
