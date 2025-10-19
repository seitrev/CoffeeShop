package org.example;
public class CoffeeShop {
    public static void main(String[] args) {

        Customer c1 = new Customer("Joseph", 200);
        Customer c2 = new Customer("Peter");
        Customer c3 = new Customer();

        System.out.println("\n=== Adding Points ===");
        c2.addPoints(150);
        c2.addPoints(20);


        System.out.println("\n=== Reward Redemption ===");
        c1.redeemReward();
        c2.redeemReward();
        c3.redeemReward();

        System.out.println("\n=== Customer Information ===");
        c1.displayCustomerInfo();
        c2.displayCustomerInfo();
        c3.displayCustomerInfo();

        Customer.displayTotalCustomers();

        System.out.println("\n=== New Customer ===");
        Customer c4 = new Customer("Diane", 50);
        c4.displayCustomerInfo();
        Customer.displayTotalCustomers();

        System.out.println("\n=== Rewards Summary ===");
        System.out.println(c1.getName() + " can redeem " + Customer.getAllowedRewardsRedemption(c1) + " reward(s).");
        System.out.println(c2.getName() + " can redeem " + Customer.getAllowedRewardsRedemption(c2) + " reward(s).");
        System.out.println(c3.getName() + " can redeem " + Customer.getAllowedRewardsRedemption(c3) + " reward(s).");
        System.out.println(c4.getName() + " can redeem " + Customer.getAllowedRewardsRedemption(c4) + " reward(s).");
    }
}
