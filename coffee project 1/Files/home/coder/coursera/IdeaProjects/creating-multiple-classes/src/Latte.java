public class Latte extends Coffee{
    String milkType;
    String syrupFlavor;


    public Latte(String name, String roast, double price, String milkType, String syrupFlavor){
        super(name, roast, price);
        this.milkType = milkType;
        this.syrupFlavor = syrupFlavor;
    }

    public void printLatteDetails(){
        System.out.println(
                "Latte Details:\n" +
                        "- Milk Type: " + this.milkType + "\n" +
                        "- Syrup Flavor: " + this.syrupFlavor + "\n" +
                        "- Total Bill: $" + this.price
        );
    }
}
