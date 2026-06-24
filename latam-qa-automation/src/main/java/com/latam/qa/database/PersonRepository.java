package com.latam.qa.database;

import com.latam.qa.data.Person;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonRepository {
    private final DatabaseManager dbManager;

    public PersonRepository() {
        this.dbManager = DatabaseManager.getInstance();
    }

    public void save(Person person) throws SQLException {
        String sql = "INSERT INTO persons (first_name, last_name, document_id, age, city, country, language, is_company) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = dbManager.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, person.getFirstName());
            pstmt.setString(2, person.getLastName());
            pstmt.setString(3, person.getDocumentId());
            pstmt.setInt(4, person.getAge());
            pstmt.setString(5, person.getCity());
            pstmt.setString(6, person.getCountry());
            pstmt.setString(7, person.getLanguage());
            pstmt.setBoolean(8, person.isCompany());
            pstmt.executeUpdate();
        }
    }

    public List<Person> findAll() throws SQLException {
        List<Person> persons = new ArrayList<>();
        String sql = "SELECT * FROM persons";

        try (Statement stmt = dbManager.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                persons.add(mapResultSetToPerson(rs));
            }
        }
        return persons;
    }

    public List<Person> findByCountry(String country) throws SQLException {
        List<Person> persons = new ArrayList<>();
        String sql = "SELECT * FROM persons WHERE country = ?";

        try (PreparedStatement pstmt = dbManager.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, country);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    persons.add(mapResultSetToPerson(rs));
                }
            }
        }
        return persons;
    }

    public void deleteAll() throws SQLException {
        String sql = "DELETE FROM persons";
        try (Statement stmt = dbManager.getConnection().createStatement()) {
            stmt.execute(sql);
        }
    }

    private Person mapResultSetToPerson(ResultSet rs) throws SQLException {
        // Implementation to map database records to Person objects
        return null;
    }
}
