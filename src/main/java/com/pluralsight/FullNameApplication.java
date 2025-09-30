package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter your name");
        System.out.println("First Name: ");
        String firstName = scanner.nextLine();

        System.out.println("Middle Name: ");
        String middleName = scanner.nextLine();

        System.out.println("Last Name: ");
        String lastName = scanner.nextLine();

        System.out.println("Suffix: ");
        String nameSuffix = scanner.nextLine();

        System.out.printf("%n");
        String fullName = firstName + " " + middleName + " " + lastName + " " + nameSuffix;

        switch (fullName) {



        }
    }
}

