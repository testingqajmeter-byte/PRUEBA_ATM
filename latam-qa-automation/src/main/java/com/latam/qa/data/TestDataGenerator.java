package com.latam.qa.data;

import com.latam.qa.database.DatabaseManager;
import com.latam.qa.database.PersonRepository;
import com.opencsv.CSVWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class TestDataGenerator {
    private final PersonDataGenerator dataGenerator;
    private final PersonRepository personRepository;
    private final List<Person> generatedPersons;

    public TestDataGenerator() {
        this.dataGenerator = new PersonDataGenerator();
        this.personRepository = new PersonRepository();
        this.generatedPersons = new ArrayList<>();
    }

    public void generateData(int numberOfRecords) throws SQLException {
        System.out.println("Generating " + numberOfRecords + " test records...");
        for (int i = 0; i < numberOfRecords; i++) {
            Person person = i % 2 == 0 ? 
                dataGenerator.generateIndividualPerson() : 
                dataGenerator.generateCompanyPerson();
            
            generatedPersons.add(person);
            personRepository.save(person);
            
            if ((i + 1) % 10 == 0) {
                System.out.println("Generated " + (i + 1) + " records");
            }
        }
        System.out.println("Data generation completed!");
    }

    public void generateDataInParallel(int numberOfRecords, int threads) throws SQLException, InterruptedException {
        System.out.println("Generating " + numberOfRecords + " records in parallel using " + threads + " threads...");
        ExecutorService executorService = Executors.newFixedThreadPool(threads);
        int recordsPerThread = numberOfRecords / threads;

        for (int i = 0; i < threads; i++) {
            final int start = i * recordsPerThread;
            final int end = (i == threads - 1) ? numberOfRecords : start + recordsPerThread;

            executorService.submit(() -> {
                try {
                    for (int j = start; j < end; j++) {
                        Person person = j % 2 == 0 ? 
                            dataGenerator.generateIndividualPerson() : 
                            dataGenerator.generateCompanyPerson();
                        
                        synchronized (generatedPersons) {
                            generatedPersons.add(person);
                            personRepository.save(person);
                        }
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            });
        }

        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.HOURS);
        System.out.println("Parallel data generation completed!");
    }

    public void exportToCSV(String filename) throws IOException {
        try (CSVWriter writer = new CSVWriter(new FileWriter(filename))) {
            String[] header = {"FirstName", "LastName", "Age", "DocumentID", "City", "Country", "Language"};
            writer.writeNext(header);

            for (Person person : generatedPersons) {
                String[] data = {
                    person.getFirstName(),
                    person.getLastName(),
                    String.valueOf(person.getAge()),
                    person.getDocumentId(),
                    person.getCity(),
                    person.getCountry(),
                    person.getLanguage()
                };
                writer.writeNext(data);
            }
        }
        System.out.println("Data exported to: " + filename);
    }

    public List<Person> getGeneratedData() {
        return new ArrayList<>(generatedPersons);
    }

    public void clearData() throws SQLException {
        personRepository.deleteAll();
        generatedPersons.clear();
        System.out.println("Data cleared!");
    }

    public static void main(String[] args) throws SQLException, IOException, InterruptedException {
        TestDataGenerator generator = new TestDataGenerator();
        
        int numberOfRecords = args.length > 0 ? Integer.parseInt(args[0]) : 50;
        boolean parallel = args.length > 1 && Boolean.parseBoolean(args[1]);
        
        if (parallel) {
            generator.generateDataInParallel(numberOfRecords, 4);
        } else {
            generator.generateData(numberOfRecords);
        }

        generator.exportToCSV("output/latam_test_data.csv");
        
        DatabaseManager.getInstance().close();
    }
}
