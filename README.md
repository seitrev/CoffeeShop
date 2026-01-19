# Labs 03 & 04 – Coffee Shop Rewards System

## Description
These laboratory activities involve developing a **Coffee Shop Rewards System** using Java.  
The system automates customer rewards by tracking points earned for purchases and allowing redemption of free drinks once a customer reaches 100 points.  
The program demonstrates object-oriented programming concepts including default and parameterized constructors, static variables and methods, and the use of the `this` keyword to access instance variables and methods.

---

## Objectives
- Implement and differentiate between default and parameterized constructors  
- Use the `this` keyword correctly to access instance variables and methods  
- Create and use static variables and static methods in Java  
- Apply object-oriented principles to a real-world problem scenario

---

## Concepts Applied
- Classes and objects  
- Constructors (default and parameterized)  
- Instance variables and methods  
- Static variables and static methods  
- The `this` keyword  
- Arrays or lists to store objects (optional)  
- Basic OOP principles: encapsulation, modularity, and reusability

---

## Project Structure
Labs03-04-CoffeeShop/
├── src/
│ ├── Customer.java
│ └── CoffeeShop.java
└── README.md

---


### File Description
- **Customer.java** – Defines the `Customer` class with:
  - Instance variables: `name`, `points`  
  - Static variable: `totalCustomers`  
  - Instance methods: `addPoints()`, `redeemReward()`, `displayCustomerInfo()`  
  - Static method: `displayTotalCustomers()`  
  - Additional method: `getAllowedRewardsRedemption()`  
- **CoffeeShop.java** – Contains the main method that:
  - Creates at least three customer objects using default and parameterized constructors  
  - Updates customer points based on purchases  
  - Redeems rewards when applicable  
  - Displays customer information and total number of customers

---

## How to Run the Program
1. Save both `Customer.java` and `CoffeeShop.java` in the `src` folder of your project.  
2. Open the project in a Java IDE (IntelliJ IDEA, Eclipse, or NetBeans).  
3. Run `CoffeeShop.java`.  
4. Follow the program output to observe customer point updates, reward redemption, and total customer tracking.

---

## System Features
- **Customer Management**
  - Create new customers with default or parameterized constructors  
  - Track each customer's points  
  - Update points for multiple transactions using `addPoints()`  
  - Redeem rewards automatically when points reach or exceed 100 using `redeemReward()`  

- **Static Functionality**
  - Track the total number of customers with the static variable `totalCustomers`  
  - Display total number of customers using the static method `displayTotalCustomers()`  
  - Calculate allowed reward redemptions per customer using `getAllowedRewardsRedemption()`  

- **Customer Information Display**
  - Show the current status of each customer including name, points, and redeemed rewards  
  - Update customer details as transactions occur

---

## Notes
- Rewards are only redeemable once a customer reaches the required points threshold  
- Static methods and variables are used to track global information (total customers)  
- The `this` keyword is applied to refer to instance variables and methods for clarity and modularity  
- The program demonstrates real-world OOP application in a customer rewards system
