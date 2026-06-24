package com.latam.qa.data;

public class CompanyPerson extends AbstractPerson {

    public CompanyPerson(String companyName, String documentId, String city, 
                         String country, String language) {
        super(companyName, "", documentId, 0, city, country, language);
    }

    @Override
    public int getAge() {
        return 0;
    }

    @Override
    public boolean isCompany() {
        return true;
    }

    @Override
    public String toString() {
        return firstName + ",,0," + documentId + "," + city + "," + country + "," + language;
    }
}
