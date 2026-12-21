Feature: ParaBank Login

  Scenario: Valid user logs in successfully
    Given I am on the ParaBank login page
    When I login with username "mohantaPriyanshu" and password "Asansol@37"
    Then I should see the Accounts Overview page

  Scenario: Invalid user cannot log in
    Given I am on the ParaBank login page
    When I login with username "wronguser" and password "wrongpass"
    Then I should see the login error message "The username and password could not be verified."