Feature: Free CRM create contacts feature
  Scenario Outline: Free CRM login test scenario
    Given user is already on login page
    When title of login page is free crm
    Then user enters "<username>" and "<Password>"
    And user is on homepage
    Then user moves to contact page
    Then user enters contact details "<firstname>" and "<lastname>"
    Then close the browser

    Examples:
      |username | Password| firstname | lastname|
      | Pradiksh99@gmail.com| Test@123| korangu | kuppan|
      | Pradiksh99@gmail.com| Test@123| Walter | White  |
      | Test | TEst | ABD | abv                         |