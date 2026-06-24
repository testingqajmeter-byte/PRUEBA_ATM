package com.latam.qa.data;

import com.github.javafaker.Faker;
import java.util.*;

public class PersonDataGenerator {
    private final Set<String> usedDocuments = new HashSet<>();
    private final Set<String> usedCombinations = new HashSet<>();
    private final Faker faker = new Faker(new Locale("es", "CO"));
    private final Random random = new Random();
    private final String[] colombianCities = {"Bogotá", "Medellín", "Cali", "Barranquilla", "Cartagena"};
    private final String[] countries = {"Colombia", "Argentina", "Chile", "Perú", "Brasil", "México"};
    private final Map<String, String> countryLanguages = new HashMap<>();

    public PersonDataGenerator() {
        countryLanguages.put("Colombia", "Español");
        countryLanguages.put("Argentina", "Español");
        countryLanguages.put("Chile", "Español");
        countryLanguages.put("Perú", "Español");
        countryLanguages.put("Brasil", "Portugués");
        countryLanguages.put("México", "Español");
    }

    public Person generateIndividualPerson() {
        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String combination = firstName + lastName;
        
        int attempts = 0;
        while (usedCombinations.contains(combination) && attempts < 100) {
            firstName = faker.name().firstName();
            lastName = faker.name().lastName();
            combination = firstName + lastName;
            attempts++;
        }
        
        usedCombinations.add(combination);

        int age = 11 + random.nextInt(69);
        String documentId = generateDocumentId(age);
        String country = countries[random.nextInt(countries.length)];
        String city = country.equals("Colombia") ? 
            colombianCities[random.nextInt(colombianCities.length)] : 
            faker.address().city();
        String language = getLanguageForCountry(country);

        return PersonFactory.createIndividualPerson(firstName, lastName, documentId, 
                                                    age, city, country, language);
    }

    public Person generateCompanyPerson() {
        String companyName = faker.company().name();
        String documentId = generateCompanyDocumentId();
        String country = countries[random.nextInt(countries.length)];
        String city = country.equals("Colombia") ? 
            colombianCities[random.nextInt(colombianCities.length)] : 
            faker.address().city();
        String language = getLanguageForCountry(country);

        return PersonFactory.createCompanyPerson(companyName, documentId, city, country, language);
    }

    private String generateDocumentId(int age) {
        String documentId;
        int attempts = 0;
        
        do {
            if (age < 18) {
                documentId = "11" + String.format("%07d", random.nextInt(10000000));
            } else {
                int numDigits = 8 + random.nextInt(4);
                documentId = String.format("%0" + numDigits + "d", random.nextInt((int) Math.pow(10, numDigits - 1)));
            }
            attempts++;
        } while (usedDocuments.contains(documentId) && attempts < 100);

        usedDocuments.add(documentId);
        return documentId;
    }

    private String generateCompanyDocumentId() {
        String documentId;
        int attempts = 0;
        
        do {
            documentId = "9" + String.format("%07d", random.nextInt(10000000));
            attempts++;
        } while (usedDocuments.contains(documentId) && attempts < 100);

        usedDocuments.add(documentId);
        return documentId;
    }

    private String getLanguageForCountry(String country) {
        if (!country.equals("Colombia")) {
            return "Portugués";
        }
        return "Español";
    }
}
