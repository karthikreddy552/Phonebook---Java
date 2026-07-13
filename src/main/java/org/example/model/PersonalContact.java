package org.example.model;

public class PersonalContact extends Contact {

    private String email;


    public PersonalContact() {}

    public PersonalContact(String name, long number, String email) {
        super(name, number);
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nEmail : " + email;
    }
}