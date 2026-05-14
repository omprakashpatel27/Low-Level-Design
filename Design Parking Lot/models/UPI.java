public class UPI implements Payment {
    String upiId;    

    public UPI(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void makePayment() {
        // Logic to process UPI payment
        System.out.println("Processing UPI payment for UPI ID: " + upiId);
    }
}