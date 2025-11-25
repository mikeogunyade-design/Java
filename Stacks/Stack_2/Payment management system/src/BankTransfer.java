public class BankTransfer extends Payment implements PaymentMethod {
    BankTransfer(double amount, String customer) {
        super(amount, customer);
    }

    @Override
    public void pay(double amount) {
        System.out.println(customer + " paid # " + amount + " via Bank Transfer");
    }

}
