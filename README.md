\# DCIT 201 Java Assignment 1



\*\*Name:\*\* Eliza Maame Yaa Dansoa Appiah



\*\*Student ID:\*\* 22456519



\## Question 1 – Encapsulation



\### Why does the class have no setBalance() method?



The class does not have a setBalance() method because the balance should not be changed directly. Instead, users must use methods such as deposit(), withdraw(), and transfer() to manage money. These methods ensure that transactions follow the necessary rules and validations.



\### Why does the class have no getPin() method?



The class does not have a getPin() method because the PIN is private and confidential. Allowing other classes or users to retrieve the PIN could expose the wallet owner's security information and make unauthorized access easier.



\### What could go wrong if balance were public?



If the balance were public, any part of the program could change it directly without using the deposit or withdrawal methods. Someone could increase the balance without depositing money or reduce it without making a withdrawal. This would bypass the wallet's security checks and could lead to incorrect balances and fraudulent transactions.

## Program output 
Valid deposit: true
Invalid deposit: false
Wrong PIN: false
Successful withdrawal: true
Successful transfer: true
Insufficient balance: false
Extra deposit: true
Daily limit exceeded: false
Transfer to null: false
Transfer to same wallet: false
Wrong old PIN: false
Invalid new PIN: false
PIN changed: true
Invalid phone caught: Invalid phone number

Final wallet details:
Ama Mensah (024****567): GHS 6500.00
Kofi Asare (055****543): GHS 1000.00

\## Question 2 – Inheritance (Transport Fares)

### Class Hierarchy

The following diagram shows how the vehicle classes are related through inheritance.

```text
                  Vehicle
                 /   |    \
                /    |     \
           Trotro   Taxi   IntercityBus
                              |
                              |
                            VipBus
```

The Vehicle class is the parent class containing common attributes and methods shared by all vehicles. Trotro, Taxi and IntercityBus inherit directly from Vehicle, while VipBus inherits from IntercityBus.

### Experiment: Overriding a Final Method

I attempted to override the `getRegistrationNumber()` method in the Taxi class.

**Code used:**

```java
@Override
public String getRegistrationNumber() {
    return "Taxi Registration";
}
```

**Compiler error received:**

```text
Taxi.java:32: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
              ^
overridden method is final
1 error
```

**Explanation:**

The compiler produced this error because the `getRegistrationNumber()` method was declared as `final` in the Vehicle class. In Java, a final method cannot be overridden by its subclasses. This prevents child classes such as Taxi from changing the implementation of that method. It ensures that the registration number is accessed consistently across all vehicle types.

### Program Output

```text
Reg: GR-1234-24 | Capacity: 15
Fare for 20 km: GHS 35.00
--------------------------------
Reg: GR-5678-24 | Capacity: 18 | Route: Madina - Accra
Fare for 20 km: GHS 21.00
--------------------------------
Reg: GR-9012-24 | Capacity: 4 | Air-conditioned: Yes
Fare for 20 km: GHS 48.00
--------------------------------
Reg: GR-3456-24 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 45.00
--------------------------------
Reg: GR-7890-24 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

\## Question 3 – Polymorphism (Staff Payroll)

### Compile-time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class. The `calculateBonus()` method has two versions. One accepts an Employee object and calculates a 10% bonus, while the other accepts an Employee object and a percentage. Java determines which method to execute based on the arguments provided.

### Run-time Polymorphism

Run-time polymorphism is demonstrated through method overriding in the employee subclasses. The `HourlyEmployee` and `CommissionEmployee` classes override the `calculatePay()` method, while the subclasses also provide their own implementation of `getRole()`. The `Intern` class overrides `getRole()`.

The `totalPayroll()` method uses a loop to call `calculatePay()` on each employee. Java selects the correct overridden method depending on the actual object.

### Why Each Employee Displays the Correct Role

Although the array is declared as `Employee[]`, it stores objects of different subclasses, including `HourlyEmployee`, `CommissionEmployee`, and `Intern`.

When `toString()` is called, it uses `getRole()` and `calculatePay()`. Java checks the actual object type at run time and executes the appropriate overridden methods. This allows each employee to display the correct role and salary even though all objects are stored in the same Employee array.

### Program Output

```text
STAFF PAYROLL
==============================
Staff ID: ST001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.00
Staff ID: ST002 | Name: Kofi Asare | Role: Hourly | Pay: GHS 3800.00
Staff ID: ST003 | Name: Abena Owusu | Role: Commission | Pay: GHS 2500.00
Staff ID: ST004 | Name: Yaw Boateng | Role: Intern | Pay: GHS 1200.00

Total Payroll: GHS 12500.00

BONUS CALCULATIONS
10% Bonus: GHS 500.00
15% Bonus: GHS 750.00

EMPLOYEE DESCRIPTIONS
Ama Mensah is a salaried employee.
Kofi Asare worked 180.0 hours.
Abena Owusu made sales of GHS 10000.00.
Yaw Boateng is on a fixed stipend of GHS 1,200.
```

\## Question 4 – Abstraction (Student Notification Service)

### Why Notification Is an Abstract Class

The `Notification` class is abstract because it provides a common structure for all notification types. It contains shared fields such as recipient and message, together with common methods such as `send()`. However, different notification channels have different ways of validating recipients, identifying their channels and calculating costs. These methods are declared abstract so that each subclass provides its own implementation.

An abstract class is suitable because all notification types share common attributes and behaviour, but they do not all work in exactly the same way.

### Why Schedulable Is an Interface

`Schedulable` is an interface because it defines a behaviour that certain notification types can perform. SMS and Email notifications can be scheduled, while Push notifications cannot. Using an interface allows classes that support scheduling to implement that behaviour without forcing every notification type to support it.

### Experiment: Creating an Object of an Abstract Class

I attempted to create an object of the abstract `Notification` class directly in the main method.

**Code used:**

```java
Notification notice = new Notification(
    "0241234567", "Hello student");
```

**Compiler error received:**

```text
NotificationTest.java:63: error: Notification is abstract; cannot be instantiated
        Notification notice = new Notification(
                              ^
1 error
```

**Explanation:**

The compiler produced this error because the Notification class is abstract and cannot be instantiated directly. An abstract class may contain abstract methods that have no implementation. Therefore, objects must be created from concrete subclasses such as SmsNotification, EmailNotification and PushNotification.

### Program Output

```text
NOTIFICATION RESULTS
==============================
Channel: SMS | Recipient: 0241234567 | Message: Your examination timetable is ... | Cost: GHS 0.05
Channel: SMS | Recipient: 0559876543 | Message: This is a long notification me... | Cost: GHS 0.10
Channel: Email | Recipient: student@gmail.com | Message: Your registration has been con... | Cost: GHS 0.00
Channel: Push Notification | Recipient: tok_1234567890 | Message: You have received a new facult... | Cost: GHS 0.00
Failed: Invalid recipient for SMS

Total Notification Cost: GHS 0.15

SCHEDULING RESULTS
==============================
SMS scheduled for 2026-12-28 09:00
SMS scheduled for 2026-12-28 09:00
Email scheduled for 2026-12-28 09:00
```

## How to Compile and Run the Programs

### Question 1 – Encapsulation
cd q1-encapsulation
javac *.java
java WalletTest

### Question 2 – Inheritance
cd q2-inheritance
javac *.java
java VehicleTest

### Question 3 – Polymorphism
cd q3-polymorphism
javac *.java
java PayrollTest

### Question 4 – Abstraction
cd q4-abstraction
javac *.java
java NotificationTest

## GitHub Repository

Repository Link: https://github.com/ElizaDansoa/dcit201-assignment1-java-22456519

## AI Use Statement

I used ChatGPT as a learning assistant to understand Java concepts, plan the structure of my classes, and troubleshoot programming errors. I reviewed the explanations, tested the programs, and made corrections to ensure that I understood how the code works.