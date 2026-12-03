package decorator.bad;

class CreditCardPayment{
    public void pay(){
        System.out.println("Processing credit card payment");
    }
}

class PaymentService{
    private CreditCardPayment payment=new CreditCardPayment();

    public void pay() {
        System.out.println("Logging");
        System.out.println("Encryption");
        payment.pay();
    }

}

public class DecoratorBad {
}
