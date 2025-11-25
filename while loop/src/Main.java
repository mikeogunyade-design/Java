public class Main {
    public static void main(String[] args) {
        int totalTrash = 22;
        int trashTocarry = 5;

        while (totalTrash > 0){
            if (totalTrash < 5){
                trashTocarry = totalTrash;
            }
            totalTrash = totalTrash - trashTocarry;
            System.out.println("Removed 5 items. total remaining: " + totalTrash);
        }
    }
}