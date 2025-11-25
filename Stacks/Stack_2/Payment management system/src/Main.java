public class Main {
    public static void main(String[] args) {
    Payment payment1 = new Card(1500, "Mike");
    Payment payment2 = new BankTransfer(500000, "Tolu");
    Payment payment3 = new Crypto(20_000, "Dipo");

    PaymentProcess process = new PaymentProcess();
    process.executePayment((PaymentMethod)payment1, payment1.amount);
    process.executePayment((PaymentMethod) payment2, payment2.amount);
    process.executePayment((PaymentMethod)payment3, payment3.amount);
    }
}
