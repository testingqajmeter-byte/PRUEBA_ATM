package com.latam.qa.data;

public class PersonFactory {
    
    public static Person createIndividualPerson(String firstName, String lastName, 
                                                String documentId, int age, 
                                                String city, String country, String language) {
        return new IndividualPerson(firstName, lastName, documentId, age, city, country, language);
    }

    public static Person createCompanyPerson(String companyName, String documentId, 
                                             String city, String country, String language) {
        return new CompanyPerson(companyName, documentId, city, country, language);
    }
}
