import java.util.Scanner;


abstract class FoodOrder {
    String itemName;
    double basePrice;

    FoodOrder(String itemName, double basePrice) {
        this.itemName = itemName;
        this.basePrice = basePrice;
    }

    
    abstract double calculatePrice();
    abstract void printDetails();
}

// ------------------ Subclass 1: Pizza ------------------
class PizzaOrder extends FoodOrder {

    boolean extraCheese;

    PizzaOrder(boolean extraCheese) {
        super("Pizza", 250);
        this.extraCheese = extraCheese;
    }

    @Override
    double calculatePrice() {
        double price = basePrice;

        if (extraCheese)
            price += 40; // Extra cheese charge

        price += price * 0.05; // 5% GST
        price += 20; // Delivery charge

        return price;
    }

    @Override
    void printDetails() {
        System.out.println("Pizza Order Details:");
        System.out.println("Base Price: " + basePrice);
        System.out.println("Extra Cheese: " + (extraCheese ? "Yes (+40)" : "No"));
    }
}

// ------------------ Subclass 2: Burger ------------------
class BurgerOrder extends FoodOrder {

    boolean isCombo;

    BurgerOrder(boolean isCombo) {
        super("Burger", 150);
        this.isCombo = isCombo;
    }

    @Override
    double calculatePrice() {
        double price = basePrice;

        if (isCombo)
            price += 60; // fries + drink

        price += price * 0.12; // 12% GST
        price += 15; // Delivery charge

        return price;
    }

    @Override
    void printDetails() {
        System.out.println("Burger Order Details:");
        System.out.println("Base Price: " + basePrice);
        System.out.println("Combo: " + (isCombo ? "Yes (+60)" : "No"));
    }
}

// ------------------ Subclass 3: Pasta ------------------
class PastaOrder extends FoodOrder {

    boolean spicy;

    PastaOrder(boolean spicy) {
        super("Pasta", 180);
        this.spicy = spicy;
    }

    @Override
    double calculatePrice() {
        double price = basePrice;

        if (spicy)
            price += 20;

        price += price * 0.10; // 10% GST
        price += 18; // Delivery charge

        return price;
    }

    @Override
    void printDetails() {
        System.out.println("Pasta Order Details:");
        System.out.println("Base Price: " + basePrice);
        System.out.println("Spicy: " + (spicy ? "Yes (+20)" : "No"));
    }
}

// ------------------ Main Class ------------------
public class FoodDeliveryApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FoodOrder order = null;

        System.out.println("===== ONLINE FOOD ORDER =====");
        System.out.println("1. Pizza");
        System.out.println("2. Burger");
        System.out.println("3. Pasta");
        System.out.print("Choose an item: ");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Extra cheese (true/false)? ");
                order = new PizzaOrder(sc.nextBoolean());
                break;

            case 2:
                System.out.print("Make it a combo (true/false)? ");
                order = new BurgerOrder(sc.nextBoolean());
                break;

            case 3:
                System.out.print("Spicy (true/false)? ");
                order = new PastaOrder(sc.nextBoolean());
                break;

            default:
                System.out.println("Invalid choice!");
                System.exit(0);
        }

        System.out.println("\n===== BILL DETAILS =====");
        order.printDetails();
        double total = order.calculatePrice();
        System.out.println("Total Amount Payable: " + total);

        sc.close();
    }
}
