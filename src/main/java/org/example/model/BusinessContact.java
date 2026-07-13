package org.example.model;

public class BusinessContact extends Contact {

    private String company;
    private String designation;


    public BusinessContact() {}

    public BusinessContact(String name, long number,
                           String company, String designation) {
        super(name, number);
        this.company = company;
        this.designation = designation;
    }

    public String getCompany() {
        return company;
    }

    public String getDesignation() {
        return designation;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nCompany : " + company +
                "\nDesignation : " + designation;
    }
}