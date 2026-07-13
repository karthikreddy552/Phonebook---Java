package org.example.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = PersonalContact.class, name = "personal"),
        @JsonSubTypes.Type(value = BusinessContact.class, name = "business"),
        @JsonSubTypes.Type(value = FamilyContact.class, name = "family")
})
public class Contact {


    private String name;
    private long number;

    // I created default constructer REQUIRED for Jackson
    public Contact() {}

    public Contact(String name, long number) {
        this.name = name;
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public long getNumber() {
        return number;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNumber(long number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return "Name : " + name +
                "\nNumber : " + number;
    }


}
