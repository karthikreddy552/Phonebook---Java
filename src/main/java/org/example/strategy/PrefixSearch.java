package org.example.strategy;

import org.example.model.Contact;

import java.util.List;

public class PrefixSearch implements SearchStrategy {

    @Override
    public void search(List<Contact> contacts, String prefix) {

        boolean found = false;

        System.out.println();

        for (Contact contact : contacts) {

            if (contact.getName().toLowerCase()
                    .startsWith(prefix.toLowerCase())) {

                System.out.println(contact);
                System.out.println("----------------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Contact Found");
        }
    }
}