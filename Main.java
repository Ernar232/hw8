import java.util.*;
interface Beverage {
    String getDescription();
    double cost();
}
class Espresso implements Beverage {
    public String getDescription() { return "Espresso"; }
    public double cost() { return 3.0; }
}

class Tea implements Beverage {
    public String getDescription() { return "Tea"; }
    public double cost() { return 2.5; }
}

class Latte implements Beverage {
    public String getDescription() { return "Latte"; }
    public double cost() { return 3.5; }
}

class Mocha implements Beverage {
    public String getDescription() { return "Mocha"; }
    public double cost() { return 4.0; }
}
abstract class BeverageDecorator implements Beverage {
    protected Beverage beverage;
    public BeverageDecorator(Beverage beverage) { this.beverage = beverage; }
    public String getDescription() { return beverage.getDescription(); }
    public double cost() { return beverage.cost(); }
}
class Milk extends BeverageDecorator {
    public Milk(Beverage beverage) { super(beverage); }
    public String getDescription() { return beverage.getDescription() + ", Milk"; }
    public double cost() { return beverage.cost() + 0.5; }
}

class Sugar extends BeverageDecorator {
    public Sugar(Beverage beverage) { super(beverage); }
    public String getDescription() { return beverage.getDescription() + ", Sugar"; }
    public double cost() { return beverage.cost() + 0.2; }
}

class WhippedCream extends BeverageDecorator {
    public WhippedCream(Beverage beverage) { super(beverage); }
    public String getDescription() { return beverage.getDescription() + ", Whipped Cream"; }
    public double cost() { return beverage.cost() + 0.7; }
}

class Syrup extends BeverageDecorator {
    public Syrup(Beverage beverage) { super(beverage); }
    public String getDescription() { return beverage.getDescription() + ", Syrup"; }
    public double cost() { return beverage.cost() + 0.6; }
}
class CafeApp {
    public static void run() {
        Beverage beverage = new Espresso();
        beverage = new Milk(beverage);
        beverage = new Sugar(beverage);
        beverage = new WhippedCream(beverage);

        System.out.println("Order: " + beverage.getDescription());
        System.out.println("Total cost: $" + beverage.cost());

        Beverage tea = new Tea();
        tea = new Syrup(new Milk(new Sugar(tea)));

        System.out.println("\nOrder: " + tea.getDescription());
        System.out.println("Total cost: $" + tea.cost());
    }
}
interface IPaymentProcessor {
    void processPayment(double amount);
}
class PayPalPaymentProcessor implements IPaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("Processing PayPal payment of $" + amount);
    }
}
class StripePaymentService {
    public void makeTransaction(double totalAmount) {
        System.out.println("Processing Stripe transaction of $" + totalAmount);
    }
}

class StripePaymentAdapter implements IPaymentProcessor {
    private StripePaymentService stripeService;
    public StripePaymentAdapter(StripePaymentService stripeService) {
        this.stripeService = stripeService;
    }
    public void processPayment(double amount) {
        stripeService.makeTransaction(amount);
    }
}

class QiwiPaymentService {
    public void payBill(double sum) {
        System.out.println("Processing Qiwi payment of $" + sum);
    }
}
class QiwiPaymentAdapter implements IPaymentProcessor {
    private QiwiPaymentService qiwiService;
    public QiwiPaymentAdapter(QiwiPaymentService qiwiService) {
        this.qiwiService = qiwiService;
    }
    public void processPayment(double amount) {
        qiwiService.payBill(amount);
    }
}

class PaymentApp {
    public static void run() {
        IPaymentProcessor paypal = new PayPalPaymentProcessor();
        paypal.processPayment(50.0);

        StripePaymentService stripeService = new StripePaymentService();
        IPaymentProcessor stripeAdapter = new StripePaymentAdapter(stripeService);
        stripeAdapter.processPayment(75.0);

        QiwiPaymentService qiwiService = new QiwiPaymentService();
        IPaymentProcessor qiwiAdapter = new QiwiPaymentAdapter(qiwiService);
        qiwiAdapter.processPayment(100.0);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== Design Patterns Demo =====");
        System.out.println("1 - Cafe System (Decorator)");
        System.out.println("2 - Payment System (Adapter)");
        System.out.print("Choose: ");
        int choice = sc.nextInt();

        System.out.println();

        if (choice == 1) {
            System.out.println("=== Cafe System ===");
            CafeApp.run();
        } else if (choice == 2) {
            System.out.println("=== Payment System ===");
            PaymentApp.run();
        } else {
            System.out.println("Invalid choice.");
        }
    }
}
