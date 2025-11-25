package com.practice;


import com.sun.source.tree.WhileLoopTree;

import java.lang.reflect.Array;
import java.sql.SQLOutput;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Passport ukPassport = new Passport("1234","United Kingdom", LocalDate.of(2025, 10, 10));
        Passport usPassport = new Passport("563", "United states",LocalDate.of(2025, 12, 6));


    }
    static class Passport{
        String number;
        String country;
        LocalDate expiryDate;

        Passport(String number,String country, LocalDate expiryDate){
            this.number = number;
            this.country = country;
            this.expiryDate = expiryDate;
        }
    }
}
