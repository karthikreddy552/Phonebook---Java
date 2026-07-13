package org.example.strategy;

import org.example.model.Contact;

import java.util.List;

public class LinearSearch implements SearchStrategy {

    @Override
    public void search(List<Contact> contacts, String name) {

        boolean found = false;

        for (Contact contact : contacts) {

            if (contact.getName().equalsIgnoreCase(name)) {

                System.out.println("\nFound (Linear Search)");
                System.out.println(contact);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Contact Not Found");
        }
    }
}