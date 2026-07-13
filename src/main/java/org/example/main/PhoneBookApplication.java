package org.example.main;

import org.example.model.BusinessContact;
import org.example.model.FamilyContact;
import org.example.model.PersonalContact;
import org.example.service.PhoneBook;
import org.example.strategy.BinarySearch;
import org.example.strategy.LinearSearch;
import org.example.strategy.PrefixSearch;

import java.util.Scanner;

public class PhoneBookApplication {


    public static String readName(Scanner sc) {

        while (true) {

            String name = sc.nextLine();

            if (name.matches("[a-zA-Z ]+")) {
                return name;
            }

            System.out.print("Invalid Name! Enter only alphabets: ");
        }
    }

    // Validate Phone Number
    public static long readNumber(Scanner sc) {

        while (true) {

            String number = sc.nextLine();

            if (number.matches("\\d{10}")) {
                return Long.parseLong(number);
            }

            System.out.print("Invalid Number! Enter exactly 10 digits: ");
        }
    }

    // Validate Email
    public static String readEmail(Scanner sc) {

        while (true) {

            String email = sc.nextLine();

            if (email.matches("^[A-Za-z0-9._%+-]+@gmail\\.com$")) {
                return email;
            }

            System.out.print("Invalid Email! Enter a valid Gmail address: ");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PhoneBook phoneBook = new PhoneBook();

        int choice;

        do {

            System.out.println("\n========== PHONEBOOK ==========");

            System.out.println("1. Add Personal Contact");
            System.out.println("2. Add Business Contact");
            System.out.println("3. Add Family Contact");
            System.out.println("4. Search By Name");
            System.out.println("5. Search By Number");
            System.out.println("6. Search By Prefix");
            System.out.println("7. Display Contacts");
            System.out.println("8. Exit");

            System.out.print("\nEnter Choice : ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid Choice! Enter a number: ");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Name : ");
                    String pname = readName(sc);

                    System.out.print("Enter Number : ");
                    long pnumber = readNumber(sc);

                    System.out.print("Enter Email : ");
                    String email = readEmail(sc);

                    phoneBook.addContact(
                            new PersonalContact(pname, pnumber, email));

                    System.out.println("Personal Contact Added.");

                    break;

                case 2:

                    System.out.print("Enter Name : ");
                    String bname = readName(sc);

                    System.out.print("Enter Number : ");
                    long bnumber = readNumber(sc);

                    System.out.print("Enter Company : ");
                    String company = sc.nextLine();

                    System.out.print("Enter Designation : ");
                    String designation = sc.nextLine();

                    phoneBook.addContact(
                            new BusinessContact(bname, bnumber, company, designation));

                    System.out.println("Business Contact Added.");

                    break;

                case 3:

                    System.out.print("Enter Name : ");
                    String fname = readName(sc);

                    System.out.print("Enter Number : ");
                    long fnumber = readNumber(sc);

                    System.out.print("Enter Email : ");
                    String femail = readEmail(sc);

                    System.out.print("Enter Relation : ");
                    String relation = sc.nextLine();

                    phoneBook.addContact(
                            new FamilyContact(fname, fnumber, femail, relation));

                    System.out.println("Family Contact Added.");

                    break;

                case 4:

                    System.out.print("Enter Name : ");
                    String name = readName(sc);

                    phoneBook.setStrategy(new LinearSearch());
                    phoneBook.search(name);

                    break;

                case 5:

                    System.out.print("Enter Number : ");
                    String number = sc.nextLine();

                    phoneBook.setStrategy(new BinarySearch());
                    phoneBook.search(number);

                    break;

                case 6:

                    System.out.print("Enter Prefix : ");
                    String prefix = sc.nextLine();

                    phoneBook.setStrategy(new PrefixSearch());
                    phoneBook.search(prefix);

                    break;

                case 7:

                    phoneBook.displayContacts();

                    break;

                case 8:

                    System.out.println("Thank You...");
                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (choice != 8);

        sc.close();
    }
}