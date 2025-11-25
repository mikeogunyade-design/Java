public class Espresso extends Coffee {
    int numberOfShots;

    public Espresso(String name, String roast, double price, int numberOfShots){
        super(name, roast, price);
        this.numberOfShots = numberOfShots;

    }

    public void printEspressoDetails(){
        double totalBill = this.price * this.numberOfShots;
        System.out.println(
                "You ordered " + this.numberOfShots + " servings of " + this.name +
                        ". Cost per serving: $" + this.price +
                        ". Total bill: $" + totalBill
        );

    }
}

