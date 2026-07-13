package org.example.strategy;

import org.example.model.Contact;

import java.util.List;

public interface SearchStrategy {

    void search(List<Contact> contacts, String key);

}