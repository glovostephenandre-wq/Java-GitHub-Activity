import java.util.Scanner;

public class CanteenOrderingSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Menu prices
        double burgerPrice = 80.00;
        double pizzaPrice = 120.00;
        double pastaPrice = 100.00;
        double sandwichPrice = 70.00;
        double milkTeaPrice = 90.00;

        // Transaction totals
        int totalQuantity = 0;
        double totalBeforeDiscount = 0.00;
        double totalDiscount = 0.00;

        String orderAgain = "Y";

        System.out.println("===== CANTEEN ORDERING SYSTEM =====");

        while (orderAgain.equalsIgnoreCase("Y")) {

            // Display menu
            System.out.println("\n----- M E N U -----");
            System.out.printf("1. Burger    - $%.2f%n", burgerPrice);
            System.out.printf("2. Pizza     - $%.2f%n", pizzaPrice);
            System.out.printf("3. Pasta     - $%.2f%n", pastaPrice);
            System.out.printf("4. Sandwich  - $%.2f%n", sandwichPrice);
            System.out.printf("5. Milk Tea  - $%.2f%n", milkTeaPrice);

            // Get order information
            System.out.print("\nEnter item number: ");
            int itemNumber = input.nextInt();

            System.out.print("Enter quantity: ");
            int quantity = input.nextInt();

            System.out.print("Are you a student? (Y/N): ");
            String studentAnswer = input.next();

            // Validate order
            boolean validItem = itemNumber >= 1 && itemNumber <= 5;
            boolean validQuantity = quantity >= 1 && quantity <= 10;
            boolean validStudent = studentAnswer.equalsIgnoreCase("Y")
                    || studentAnswer.equalsIgnoreCase("N");

            if (!validItem || !validQuantity || !validStudent) {

                System.out.println(
                    "Invalid order! Please enter a valid item and quantity."
                );

                // Ask for another order
                System.out.print("\nDo you want to order again? (Y/N): ");
                orderAgain = input.next();

                // Skip the rest of this order
                continue;
            }

            // Determine item price
            double itemPrice = 0.00;

            switch (itemNumber) {
                case 1:
                    itemPrice = burgerPrice;
                    break;

                case 2:
                    itemPrice = pizzaPrice;
                    break;

                case 3:
                    itemPrice = pastaPrice;
                    break;

                case 4:
                    itemPrice = sandwichPrice;
                    break;

                case 5:
                    itemPrice = milkTeaPrice;
                    break;
            }

            // Calculate subtotal
            double subtotal = itemPrice * quantity;

            // Determine discount
            double discountRate;

            if (studentAnswer.equalsIgnoreCase("Y") && subtotal >= 500) {
                // Student + $500 or more = 15%
                discountRate = 0.15;
            }
            else if (studentAnswer.equalsIgnoreCase("Y")) {
                // Student = 10%
                discountRate = 0.10;
            }
            else if (subtotal >= 500) {
                // Non-student + $500 or more = 5%
                discountRate = 0.05;
            }
            else {
                // No discount
                discountRate = 0.00;
            }

            // Calculate discount and final order total
            double discount = subtotal * discountRate;
            double orderTotal = subtotal - discount;

            // Update transaction totals
            totalQuantity += quantity;
            totalBeforeDiscount += subtotal;
            totalDiscount += discount;

            // Display order information
            System.out.printf("%nSubtotal: $%.2f%n", subtotal);
            System.out.printf("Discount: $%.2f%n", discount);
            System.out.printf("Order total: $%.2f%n", orderTotal);

            // Ask if customer wants another order
            System.out.print("\nDo you want to order again? (Y/N): ");
            orderAgain = input.next();
        }

        // Final computation
        double finalAmount = totalBeforeDiscount - totalDiscount;

        // Display final summary
        System.out.println("\n===== FINAL SUMMARY =====");
        System.out.println("Total quantity of items purchased: "
                + totalQuantity);

        System.out.printf("Total amount before deductions: $%.2f%n",
                totalBeforeDiscount);

        System.out.printf("Total deduction: $%.2f%n",
                totalDiscount);

        System.out.printf("Final amount to pay: $%.2f%n",
                finalAmount);

        System.out.println("=========================");

        input.close();
    }
}