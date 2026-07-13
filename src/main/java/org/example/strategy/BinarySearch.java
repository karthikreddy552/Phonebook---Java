package org.example.strategy;

import org.example.model.Contact;

import java.util.Comparator;
import java.util.List;

public class BinarySearch implements SearchStrategy {

    @Override
    public void search(List<Contact> contacts, String key) {

        if (contacts.isEmpty()) {
            System.out.println("PhoneBook is Empty.");
            return;
        }

        long number;
        try {
            number = Long.parseLong(key.trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
            return;
        }

        // Sort a copy so the original list order (and file order) is untouched
        List<Contact> sorted = new java.util.ArrayList<>(contacts);
        sorted.sort(Comparator.comparingLong(Contact::getNumber));

        int low = 0;
        int high = sorted.size() - 1;

        while (low <= high) {

            int mid = (low + high) / 2;
            Contact contact = sorted.get(mid);

            if (contact.getNumber() == number) {

                System.out.println("\nFound (Binary Search)");
                System.out.println(contact);
                return;

            } else if (contact.getNumber() < number) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Contact Not Found");
    }
}