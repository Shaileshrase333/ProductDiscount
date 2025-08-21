package ExceptionHandling16July.ProductDiscount;

import java.util.Scanner;

public class ProdustDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter price: ");
            double price = sc.nextDouble();

            System.out.print("Enter discount (%): ");
            double discount = sc.nextDouble();

            if (price <= 0)
                throw new InvalidPriceException("Price must be > 0.");

            if (discount < 0 || discount > 50)
                throw new InvalidDiscountException("Discount must be between 0 and 50.");

            double finalPrice = price - (price * discount / 100);
            System.out.println("Final price after discount: ₹" + finalPrice);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Thank you for using the discount system.");
        }

        sc.close();
    }
}
