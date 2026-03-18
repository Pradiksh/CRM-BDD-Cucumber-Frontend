Feature: Free CRM create deals feature
  Scenario: Free CRM login test scenario
    Given user is already on login page
    When title of login page is free crm
    Then user enters username and Password
    |username|password|
      | Pradiksh99@gmail.com | Test@123 |
    And user is on homepage
    Then user moves to deals page
    Then user enters deal details
    |title|amount|probablity|comission|
    |  Deal1 | 1000 | 50 | 10 |
    |  Deal2 | 2000 | 60 | 20 |
    |  Deal3 | 3000 | 70 | 30 |

    Then close the browser