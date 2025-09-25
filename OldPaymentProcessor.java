public class OldPaymentProcessor implements PaymentProcessor {

    @Override
    public void pay(double amount) {
        System.out.println("Processing payment via OldPaymentProcessor: " + amount + " USD");
    }

}
