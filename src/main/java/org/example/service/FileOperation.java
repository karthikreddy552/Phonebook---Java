package org.example.service;

import com.fasterxml.jackson.core.type.TypeReference; // used to call list The JSON contains a List<Contact>
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.Contact;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileOperation {

    private static final String FILE_PATH = "contacts.json";

    private static final ObjectMapper mapper = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);


    public static List<Contact> readJsonFile() {

        File file = new File(FILE_PATH);

        System.out.println("Reading contacts from: " + file.getAbsolutePath());

        if (!file.exists() || file.length() == 0) {
            System.out.println("(file does not exist yet or is empty - starting with an empty PhoneBook)");
            return new ArrayList<>();
        }

        try {
            List<Contact> contacts = mapper.readValue(file, new TypeReference<List<Contact>>() {});
            System.out.println("Loaded " + contacts.size() + " contact(s).");
            return contacts;
        } catch (IOException e) {
            // Don't silently swallow this - if the file exists but can't be parsed
            // (e.g. it's an old file saved before the "type" field existed),
            // say so clearly instead of quietly starting with an empty list.
            System.out.println("WARNING: Could not read " + file.getAbsolutePath()
                    + " (" + e.getMessage() + "). Starting with an empty PhoneBook. "
                    + "If this file was created by an older version of this program, "
                    + "delete it and it will be recreated on the next add.");
            return new ArrayList<>();
        }
    }

    // WRITE JSON - accepts the super class list; Jackson writes the "type"
    // discriminator for each element based on its actual runtime subtype.
    public static void writeToJsonFile(List<Contact> contacts) {

        File file = new File(FILE_PATH);

        try {
            // IMPORTANT: must use writerFor(TypeReference<List<Contact>>) here, not just
            // writerWithDefaultPrettyPrinter().writeValue(file, contacts).
            // When Jackson serializes a bare List, it can't see the "List<Contact>"
            // generic info at runtime (type erasure) and falls back to treating each
            // element as Object, which silently DROPS the "type" discriminator that
            // @JsonTypeInfo needs. Explicitly passing the TypeReference tells Jackson
            // the element type is Contact, so it correctly compares each element's
            // runtime class against Contact and writes "type": "personal"/"business"/"family".
            mapper.writerFor(new TypeReference<List<Contact>>() {})
                    .withDefaultPrettyPrinter()
                    .writeValue(file, contacts);
            System.out.println("Saved " + contacts.size() + " contact(s) to: " + file.getAbsolutePath());

        } catch (IOException e) {
            System.out.println("ERROR: Could not save contacts to " + FILE_PATH
                    + " (" + e.getMessage() + ")");
        }
    }
}