# DCIT 201 Assignment 1

Name: Charles kofi Akuffo 
Student ID: 22460763
Repository: https://github.com/Charles5611/dcit201-assignment1-java-YOURID

## Question 1

Run:

```
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Kofi withdraws more than balance: false
Withdraw 4500 (breaks daily limit): false
Change PIN with wrong old PIN: false
Change PIN to 12: false
Change PIN to 4321: true
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
Ama's transactions: 3
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (020****543): GHS 300.00
```

In your README:

There is no setBalance() because the balance should only change through deposit(), withdraw() and transfer(), which check the rules. There is no getPin() because the PIN is secret; the class only needs to compare it with what the user types. If balance were public, any code could set it to any value, even negative, and skip the PIN check, the daily limit and the transaction count.

## Question 2

Run:

```
cd q2-inheritance
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1000-24 | Capacity: 5
Fare for 20 km: GHS 35.00
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GW-2222-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 45.60
Reg: AS-3333-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GT-4444-25 | Capacity: 33 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```

In your README:

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Compiler error when overriding getRegistrationNumber() in Taxi:

```
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```

The method is declared final in Vehicle, so no subclass may override it.

## Question 3

Run:

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```
S001 | Efua Owusu | Salaried | GHS 4000.00
H002 | Yaw Asante | Hourly | GHS 3500.00
C003 | Abena Darko | Commission | GHS 2750.00
I004 | Kojo Appiah | Intern | GHS 1200.00
Total payroll: GHS 11450.00
Bonus (10%): GHS 400.00
Bonus (15%): GHS 600.00
Efua Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Abena Darko sold GHS 15000.00
Kojo Appiah is on a fixed amount
```

In your README:

Compile-time polymorphism: the two overloaded calculateBonus() methods. The compiler picks one from the arguments.

Run-time polymorphism: the overridden calculatePay() and getRole() methods. The array type is Employee[], but each element is really a subclass object. Java chooses the method from the object's actual class while the program runs, so each employee prints its own role.

## Question 4

Run:

```
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Lectures start Monday. (cost GHS 0.05)
SMS to 0209876543: Exam notice. Exam notice. Exam... (cost GHS 0.10)
Email to student@st.ug.edu.gh: Your results are now available... (cost GHS 0.00)
FAILED: invalid Email recipient: student.ug.edu.gh
Push to tok_abc12345: Class cancelled today. (cost GHS 0.00)
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
Email to student@st.ug.edu.gh scheduled for 2027-01-11 08:00
```

In your README:

Compiler error for new Notification(...):

```
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        new Notification("a", "b");
        ^
1 error
```

Notification is abstract: it has methods with no body, so an object of it cannot be created.

Notification is an abstract class because all channels share fields, a constructor and the send() method. Schedulable is an interface because it is only an ability that some channels have (SMS and email, not push), and it holds no shared data.

## Use of AI

•	I use AI tools to explain concepts and error messages.