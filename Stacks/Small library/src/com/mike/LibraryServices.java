package com.mike;

import java.awt.print.Book;
import java.lang.reflect.Member;
import java.util.ArrayList;
import java.util.Scanner;

public class LibraryServices {
    ArrayList<Book>bookList = new ArrayList<>();
    ArrayList<Member>memberList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);


    public LibraryServices(){
        System.out.println("Library Service Initialized...");
    }

    public void addBook(){
        System.out.println("Enter Book Title");
        String title = scanner.nextLine();

        System.out.println("Enter Author Name:");
        String author = scanner.nextLine();

        Book newBook = new Book(title, author, bookList.add(newBook));
        System.out.println("Book successfully added");
    }

    public void registerMember(){
        System.out.println("Enter member name");
        String name = scanner.nextLine();

        System.out.println("Enter phone number");
        String number = scanner.nextLine();

        Member m = new Member(name, number, registerMember(m));
        System.out.println("Member successfully registered");
    }

    public void borrowBook( {
        System.out.println("Enter Member Name");
        String memberName = scanner.nextLine();

        Member member = findMember(memberName);

    }
}
