public class Main {
    public static void main(String[] args) {
        System.out.println("Congratulations!! You have successfully booked the tickets\n");
        String firstName = "Sandy";
        String lastName = "Jones";
        String movieTitle = "The Source Code";
        System.out.println("Movie: " + movieTitle);
        int numberOftickets = 8;
        System.out.println("Number of tickets: " + numberOftickets);
        double pricePerticket = 10.57;
         System.out.println("Price per ticket: " + pricePerticket);
         double totalPrice= numberOftickets * pricePerticket;
         System.out.println("total price of X tickets: $" + totalPrice );
        //TODO 3: Concatenate first name and last name into new variable username with no space in between
        // first and last name and convert them to lower case
        String userName = firstName.toLowerCase() + lastName.toLowerCase();
        // TODO 4: Convert the movie title to upper case and assign to variable movieName
        String formattedmovieTitle = movieTitle.toUpperCase();
        // TODO 5: Write multiple print statements to match your output as per the Final Expected Output
        System.out.println("Username: " + userName);
        System.out.println("Movie: " + formattedmovieTitle);
        System.out.println("Thank you for choosing us for booking your movie tickets\n");
        System.out.println("Enjoy your movie!!!\n");


    }
}
