public class Main {
    public static void main(String[] args) {
        PaymentProcessor oldProcessor = new OldPaymentProcessor();
        oldProcessor.pay(100.0);

        // Using new processor with adapter class
        PaymentProcessor adaptedProcessor = new PaymentAdapter(new NewPaymentService());
        adaptedProcessor.pay(200.0);
    }
}
