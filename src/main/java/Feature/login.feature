
Feature: Free CRM login feature
  Scenario Outline: Free CRM login test scenario
    Given user is already on login page
    When title of login page is free crm
    Then user enters "<username>" and "<Password>"
    And user is on homepage
    Then close the browser

    Examples:
    |username | Password|
    | Pradiksh99@gmail.com| Test@123|
    | Test | TEst |