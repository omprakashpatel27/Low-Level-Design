public class CreditCard implements Payment{
    String cardNumber;
    String cardHolderName;
    String expiryDate;
    String cvv;

    public CreditCard(String cardNumber, String cardHolderName, String expiryDate, String cvv) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
    }

    @Override
    public void makePayment() {
        // Logic to process credit card payment
        System.out.println("Processing credit card payment for card number: " + cardNumber);
    }	
}
