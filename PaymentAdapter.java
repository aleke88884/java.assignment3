public class PaymentAdapter implements PaymentProcessor {
    private final NewPaymentService newPaymentService;

    public PaymentAdapter(NewPaymentService paymentService) {
        this.newPaymentService = paymentService;
    }

    @Override
    public void pay(double amount) {
        newPaymentService.makePayment(amount);
    }

}
