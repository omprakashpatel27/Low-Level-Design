public class PaymentService {
    Payment payment;

    public PaymentService(Payment payment) {
        this.payment = payment;
    }
    
    public void processPayment() {
        payment.makePayment();
    }
}
