
abstract class Payment {
    double amount;

    
    Payment(double amount) {
        this.amount = amount;
        System.out.println("Amount: " + amount);
    }

    
    abstract void pay();
}


class UpiPayment extends Payment {

    UpiPayment(double amount) {
        super(amount);  
    }

    @Override
    void pay() {
        System.out.println("Payment of " + amount + " done through UPI.");
    }
}


public class PaymentTest {
    public static void main(String[] args) {
        Payment p = new UpiPayment(500.0);
        p.pay();
    }
}

