import java.util.*;
class InvalidPriceException extends Exception {
    InvalidPriceException(String msg) {
        super(msg);
    }
}
class InvalidQuantityException extends Exception {
    InvalidQuantityException(String msg) {
        super(msg);
    }
}
class Product {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter product price: ");
            double price = sc.nextDouble();
            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();
            if (price <= 0) {
                throw new InvalidPriceException("Invalid price!");
            }
            if (quantity < 0) {
                throw new InvalidQuantityException("Invalid quantity!");
            }
            if (quantity == 0) {
                System.out.println("Please select at least one product!");
            } else {
                double total = price * quantity;
                System.out.println("Total Amount: " + total);
            }
        }
        catch (InvalidPriceException e) {
            System.out.println(e.getMessage());
        }
        catch (InvalidQuantityException e) {
            System.out.println(e.getMessage());
        }
        catch (InputMismatchException e) {
            System.out.println("Invalid input! Enter numbers only.");
        }
        finally {
            sc.close();
        }
    }
}
