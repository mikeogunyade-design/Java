//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        double amountInUSD = 100.0;
        double exchangeRateUSDToEUR = 0.85;
        System.out.println("AmountinUSD: " + amountInUSD);
        amountInUSD *= exchangeRateUSDToEUR;
        System.out.println("amount in EUR after conversion: " + amountInUSD);
        amountInUSD -= 55;
        System.out.println("Amount in EUR after expenditure: " + amountInUSD);
        amountInUSD = amountInUSD / exchangeRateUSDToEUR;
        System.out.printf("Amount in USD after converting back: %.2f", amountInUSD);
    }
}