package org.example.service;

import org.example.model.Contact;
import org.example.strategy.SearchStrategy;

import java.util.List;

public class PhoneBook {

    private final List<Contact> contacts;
    private SearchStrategy strategy;

    public PhoneBook() {
        contacts = FileOperation.readJsonFile();
    }

    public void addContact(Contact contact) {

        contacts.add(contact);

        FileOperation.writeToJsonFile(contacts);
    }

    public void displayContacts() {

        if (contacts.isEmpty()) {
            System.out.println("PhoneBook Empty");
            return;
        }

        for (Contact contact : contacts) {
            System.out.println(contact);
            System.out.println("--------------------------");
        }
    }

    public void setStrategy(SearchStrategy strategy) {
        this.strategy = strategy;
    }

    public void search(String key) {
        strategy.search(contacts, key);
    }
}