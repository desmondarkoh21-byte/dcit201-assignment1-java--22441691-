# dcit201-assignment1-java--22441691-
 dcit201 JAVA assignment 1
**Name:** Desmond Arkoh

**Student ID:** 22441691

**GitHub Repository:**  dcit201-assignment1-java-22441691 


# Question 1: Encapsulation

## How to Run
1. Open the q1-encapsulation folder.
2. Open the terminal.
3. Compile using: javac *.java
4. Run using: java WalletTest

## Program Output
Valid Deposit: true
Invalid Deposit: false
Wrong PIN Withdrawal: false
Successful Withdrawal: true
Successful Transfer: true
Withdrawal Above Balance: false
Daily Limit Withdrawal: false
PIN Change: true
Invalid Phone Number Caught: Invalid phone number

Final Wallet Details:
Emmanuella Bonsu (024****567): GHS 1500.00   
kojo Owusu (055****543): GHS 1500.00
---

## Explanation
The class does not have a setBalance() method because we do not want people to change the wallet balance anyhow. The balance should only change when someone makes a successful deposit, withdrawal or transfer. This helps to prevent people from adding money to their wallets without actually depositing it.The class also does not have a getPin() method because the PIN is private and should not be seen by other people. If a getPin() method were provided, someone could easily access the wallet owner's PIN, which could cause security problems. If the balance were public, anyone could change it directly without following the proper wallet procedures. For example, someone could increase their balance without depositing money or reduce it without making a withdrawal. This could also cause problems with the transaction count and daily withdrawal limit. Therefore, making the balance and PIN private helps to protect the wallet and makes sure that all transactions follow the correct rules.

# Question 2: Inheritance

## How to Run
1. Open the q2-inheritance folder.
2. Compile using: javac *.java
3. Run using: java VehicleTest

## Program Output
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Accra
Fare for 20 km: GH?21.00
-----------------------------
Reg: GT-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GH?48.00
-----------------------------
Reg: AS-2345-24 | Capacity: 50 | Company: VIP Jeoun
Fare for 20 km: GH?50.00
-----------------------------
Reg: GT-9876-24 | Capacity: 40 | Company: STC | Wi-Fi: Yes
Fare for 20 km: GH?90.00
----------------------------- 

## Class Hierarchy
                  Vehicle
                     |
          +----------+----------+
          |          |          |
        Trotro      Taxi    IntercityBus
                                |
                              VipBus

## Explanation
The getRegistrationNumber() method in the Vehicle class is declared as final. In Java, when a method is declared as final, it cannot be overridden by any subclass. Since Taxi inherits from Vehicle, it can use the getRegistrationNumber() method, but it cannot change or provide a new implementation of it. Therefore, when we try to override the method in the Taxi class, the compiler produces an error because the method is final.

# Question 3: Polymorphism

## How to Run
1. Open the q3-polymorphism folder.
2. Compile using: javac *.java
3. Run using: java PayrollTest

## Program Output
===== STAFF PAYROLL =====

Staff ID: ST001
Name: John
Role: Salaried
Pay: GHS 5000.0
----------------------

Staff ID: ST002
Name: Peter
Role: Hourly
Pay: GHS 5700.0
----------------------

Staff ID: ST003
Name: Mary
Role: Commission
Pay: GHS 2500.0
----------------------

Staff ID: ST004
Name: David
Role: Intern
Pay: GHS 1200.0
----------------------

Total Payroll: GHS 14400.0

===== BONUS CALCULATION =====

10% Bonus for John: GHS 500.0
15% Bonus for John: GHS 750.0

===== EMPLOYEE DESCRIPTIONS =====

John receives a fixed monthly salary.
Peter worked 180.0 hours.
Mary made sales worth GHS 10000.0
David receives a fixed amount of GHS 1200.

## Explanation
                  Vehicle
                     |
        +------------+------------+
        |            |            |
      Trotro        Taxi      IntercityBus
                                  |
                                VIPBus
    The error occurs because the getRegistrationNumber() method in the parent class Vehicle was declared using the keyword final.
In Java, when a method is declared final, child classes are not allowed to override or change that method.Therefore, the Taxi class cannot provide its own implementation of getRegistrationNumber().The final keyword protects the registration number method from being overridden by subclasses.
---

# Question 4: Abstraction

## How to Run
1. Open the q4-abstraction folder.
2. Compile using: javac *.java
3. Run using: java NotificationTest

## Program Output
===== ALL NOTIFICATIONS =====

Channel: SMS
Recipient: 0241234567
Message: Your examination timetable is...
Cost: GHS 0.05
----------------------

Channel: Email
Recipient: student@gmail.com
Message: Your assignment submission dea...
Cost: GHS 0.0
----------------------

Channel: Push Notification
Recipient: tok_1234567890
Message: You have received a new facult...
Cost: GHS 0.0
----------------------

Failed: Invalid recipient - 12345
----------------------

Channel: SMS
Recipient: 0551234567
Message: Dear student, please be informe...
Cost: GHS 0.1
----------------------

Total Notification Cost: GHS 0.15

===== SCHEDULED NOTIFICATIONS =====

SMS scheduled for 2026-12-28 09:00
Email scheduled for 2026-12-28 09:00
SMS scheduled for 2026-12-28 09:00

## Explanation
The compiler shows an error because Notification is an abstract class, and abstract classes cannot be instantiated directly. Its abstract methods must first be implemented by its subclasses.
Notification is an abstract class because it provides common properties and methods for all notification types. `Schedulable` is an interface because it defines the ability to schedule notifications. SMS and Email can be scheduled, but Push cannot.
In simple terms, an abstract class provides a common structure, while an interface defines what a class can do.

---

# AI Assistance Declaration
I used my vscode Ai to help me solve my errors after typing with debugging my program along coding 
