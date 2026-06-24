package com.latam.qa.data;

public abstract class AbstractPerson implements Person {
    protected String firstName;
    protected String lastName;
    protected String documentId;
    protected int age;
    protected String city;
    protected String country;
    protected String language;

    public AbstractPerson(String firstName, String lastName, String documentId, 
                          int age, String city, String country, String language) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.documentId = documentId;
        this.age = age;
        this.city = city;
        this.country = country;
        this.language = language;
    }

    @Override
    public String getFirstName() {
        return firstName;
    }

    @Override
    public String getLastName() {
        return lastName;
    }

    @Override
    public String getDocumentId() {
        return documentId;
    }

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public String getCity() {
        return city;
    }

    @Override
    public String getCountry() {
        return country;
    }

    @Override
    public String getLanguage() {
        return language;
    }
}
