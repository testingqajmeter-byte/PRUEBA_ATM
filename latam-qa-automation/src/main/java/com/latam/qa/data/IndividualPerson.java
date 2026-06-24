package com.latam.qa.data;

public class IndividualPerson extends AbstractPerson {

    public IndividualPerson(String firstName, String lastName, String documentId,
                            int age, String city, String country, String language) {
        super(firstName, lastName, documentId, age, city, country, language);
    }

    @Override
    public boolean isCompany() {
        return false;
    }

    @Override
    public String toString() {
        return firstName + "," + lastName + "," + age + "," + documentId + 
               "," + city + "," + country + "," + language;
    }
}
