public class Electronics extends Product {
    int warrantyPeriodsInMonths;

    public Electronics(String name, double price, int warrantyPeriodsInMonths){
        super(name, price);
        this.warrantyPeriodsInMonths = warrantyPeriodsInMonths;
    }


    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Warranty: " + warrantyPeriodsInMonths + " months");
    }
}
