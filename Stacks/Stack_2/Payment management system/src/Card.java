public class Card extends Payment implements PaymentMethod {

    Card(double amount, String customer) {
        super(amount, customer);
    }

    @Override
    public void pay(double amount) {
        System.out.println(customer + " paid # " + amount + " using Card");
    }
}
