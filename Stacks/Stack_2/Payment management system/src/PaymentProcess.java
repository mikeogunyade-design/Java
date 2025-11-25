public class PaymentProcess {
    void executePayment(PaymentMethod method, double amount){
        method.pay(amount);
    }
}
