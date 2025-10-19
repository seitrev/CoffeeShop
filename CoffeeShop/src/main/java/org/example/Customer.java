package org.example;

public class Customer {
    private String name;
    private int points;
    private static int totalCustomers = 0;

    public Customer() {
        this.name = "Unknown";
        this.points = 0;
        totalCustomers++;
    }

    public Customer(String name) {
        this.name = name;
        this.points = 0;
        totalCustomers++;
    }

    public Customer(String name, int points) {
        this.name = name;
        this.points = points;
        totalCustomers++;
    }

    public void addPoints(int earnedPoints) {
        this.points += earnedPoints;
        System.out.println(name + " earned " + earnedPoints + " points. Total points: " + points);
    }

    public void redeemReward() {
        if (points >= 100) {
            points -= 100;
            System.out.println("Congratulations "+name + "! You redeemed a free drink! Remaining points: " + points);
        } else {
            System.out.println(name + " does not have enough points to redeem a drink.");
        }
    }

    public void displayCustomerInfo() {
        System.out.println("Name: " + this.name + "\nPoints: " + this.points);
        System.out.println("-------------------------");
    }

    public static void displayTotalCustomers() {
        System.out.println("Total Registered Customers: " + totalCustomers);
    }

    public static int getAllowedRewardsRedemption(Customer c) {
        return c.points / 100;
    }
    //optional for private
    public String getName() {
        return name;
    }
}