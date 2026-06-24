# language: en
Feature: Flight search on LATAM Airlines

  Scenario: Successful flight search with valid data
    Given que abro el sitio web de LATAM en modo incógnito
    When busco un vuelo con datos válidos
    Then debo ver los resultados de búsqueda de vuelos

  Scenario: Search with non-existent destination
    Given que abro el sitio web de LATAM en modo incógnito
    When busco un vuelo con destino inexistente
    Then debo ver un mensaje de error

  Scenario: Search with past date
    Given que abro el sitio web de LATAM en modo incógnito
    When intento buscar un vuelo con fecha anterior
    Then debo ver un mensaje de error
