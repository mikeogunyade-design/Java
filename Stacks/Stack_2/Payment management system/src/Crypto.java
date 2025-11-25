public class Crypto extends Payment implements PaymentMethod{
    Crypto(double amount, String customer) {
        super(amount, customer);
    }

    @Override
    public void pay(double amount) {
        System.out.println(customer + " paid # " + amount + " using Crypto Transfer");
    }
}
