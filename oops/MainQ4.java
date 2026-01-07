class Payment {
    void pay(double amount) {
        System.out.println("Payment of " + amount + " processed");
    }
}class CreditCardPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}
class UPIPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}
public class MainQ4{
    public static void main(String[] args) {
        // Parent reference
        Payment payment;

        // Credit Card Payment
        payment = new CreditCardPayment();
        payment.pay(500);

        // UPI Payment
        payment = new UPIPayment();
        payment.pay(300);
    }
}

