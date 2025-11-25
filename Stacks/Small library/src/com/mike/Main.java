package com.mike;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryServices library = new LibraryServices();
        Scanner scamner = new Scanner(System.in);

        while (true){
            System.out.println("\n======Library Menu=====");
            System.out.println("1.Add Book");
            System.out.println("2.Register Member");
            System.out.println("3.Borrow Book");
            System.out.println("4.Return Book");
            System.out.println("5.Search Book");
            System.out.println("6.List All Book");
            System.out.println("7.Exit");
            System.out.println("Enter your choice: ");
            int choice = scamner.nextInt();
            scamner.nextLine();

            if (choice == 1){
                library.addBook();
            } else if (choice == 2) {
                System.out.println("Resgister Book");

            }

        }


    }
}
