package decorator.good;

interface Payment{
    void pay();
}

class CreditCardPayment implements Payment{
    public void pay(){
        System.out.println("Processing credit card payment");
    }
}

class LoggingDecorator implements Payment{
    private Payment payment;
    public LoggingDecorator(Payment payment){
        this.payment=payment;
    }
    public void pay(){
        System.out.println("Logging before processing payment");
        payment.pay();
    }
}

class EncryptionDecorator implements Payment{
    private Payment payment;
    public EncryptionDecorator(Payment payment){
        this.payment=payment;
    }

    public void pay(){
        System.out.println("Encrypting before processing payment");
        payment.pay();
    }
}

public class DecoratorGood{
    public static void main(String[] args){

        Payment paymentService=new CreditCardPayment();
        Payment loggingDecorator=new LoggingDecorator(paymentService);
        Payment encryptionDecorator=new EncryptionDecorator(loggingDecorator);

        encryptionDecorator.pay();

    }
}
