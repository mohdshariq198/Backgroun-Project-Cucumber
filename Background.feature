Feature: Login Functionality for Background

  Background:
    Given User is on Home Page1
    When User Navigate to LogIn Page1
    And User enters username and password1
    Then Message displayed Login Successfully1

  Scenario: Print the text of First Product in Desktops
    When User clicks on Computers
    And User clicks on Desktop
    Then User sorts by Price
    Then User prints the text for first product displayed in desktop

  Scenario: Print the text of First Product in Notebooks
    When User clicks on Computers again
    And User clicks on Notebooks
    Then User sorts by Name
    Then User prints the text for Second product displayed in Notebook
