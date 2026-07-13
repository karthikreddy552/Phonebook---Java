package org.example.model;

public class FamilyContact extends PersonalContact {

    private String relation;


    public FamilyContact() {}

    public FamilyContact(String name, long number,
                         String email, String relation) {
        super(name, number, email);
        this.relation = relation;
    }

    public String getRelation() {
        return relation;
    }

    public void setRelation(String relation) {
        this.relation = relation;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nRelation : " + relation;
    }
}