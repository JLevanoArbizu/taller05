@tallerCinco @calculator
Feature: Calculator

  Scenario: Suma
    Given Admin is using the calculator
    When he adds 9 and 5
    Then he should have the result 14

  Scenario: Resta
    Given Admin is using the calculator
    When he subtracts 5 from 9
    Then he should have the result 4

  Scenario: Multiplicacion
    Given Admin is using the calculator
    When he multiplies 9 by 5
    Then he should have the result 45

  Scenario: Division
    Given Admin is using the calculator
    When he divides 5 by 5
    Then he should have the result 1
