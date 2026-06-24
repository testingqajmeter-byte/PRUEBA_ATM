package com.latam.qa.data;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class PersonDataGeneratorTest {
    
    private PersonDataGenerator generator;

    @Before
    public void setUp() {
        generator = new PersonDataGenerator();
    }

    @Test
    public void testGenerateIndividualPerson() {
        Person person = generator.generateIndividualPerson();
        
        assertNotNull(person);
        assertFalse(person.isCompany());
        assertNotNull(person.getFirstName());
        assertNotNull(person.getLastName());
        assertTrue(person.getAge() >= 11 && person.getAge() <= 79);
        assertTrue(person.getDocumentId().length() >= 8);
    }

    @Test
    public void testGenerateCompanyPerson() {
        Person company = generator.generateCompanyPerson();
        
        assertNotNull(company);
        assertTrue(company.isCompany());
        assertNotNull(company.getFirstName());
        assertTrue(company.getDocumentId().startsWith("9"));
    }

    @Test
    public void testUniqueCombinations() {
        Person person1 = generator.generateIndividualPerson();
        Person person2 = generator.generateIndividualPerson();
        
        String combo1 = person1.getFirstName() + person1.getLastName();
        String combo2 = person2.getFirstName() + person2.getLastName();
        
        assertNotEquals(combo1, combo2);
    }

    @Test
    public void testUniqueDocuments() {
        Person person1 = generator.generateIndividualPerson();
        Person person2 = generator.generateIndividualPerson();
        
        assertNotEquals(person1.getDocumentId(), person2.getDocumentId());
    }

    @Test
    public void testLanguageValidation() {
        for (int i = 0; i < 10; i++) {
            Person person = generator.generateIndividualPerson();
            
            if (!person.getCountry().equals("Colombia")) {
                assertFalse("Language should not be Spanish for non-Colombian countries",
                    person.getLanguage().equals("Español"));
            }
        }
    }

    @Test
    public void testPersonFactory() {
        Person individual = PersonFactory.createIndividualPerson(
            "Juan", "Perez", "12345678", 25, "Bogotá", "Colombia", "Español"
        );
        
        assertNotNull(individual);
        assertFalse(individual.isCompany());
        assertEquals("Juan", individual.getFirstName());
    }

    @Test
    public void testCompanyPersonFactory() {
        Person company = PersonFactory.createCompanyPerson(
            "ACME Corp", "987654321", "Bogotá", "Colombia", "Español"
        );
        
        assertNotNull(company);
        assertTrue(company.isCompany());
        assertEquals("ACME Corp", company.getFirstName());
    }
}
