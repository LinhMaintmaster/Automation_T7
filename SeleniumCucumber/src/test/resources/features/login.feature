Feature: Login
  Background: Open website
    When User opens web site
    Then Login page should be displayed

  @smoke @login
  Scenario: Login page successfully with value information
    When User enters user name "mngr123"
    And User enters password "Abc@1234"
    And User hits on submit button
    Then User login successfully

  @regression @login
  Scenario: Login page unsuccessful with invalid information
    When User enters invalid user name
    And User enters invalid password
    And User hits submit button
    Then A warning message should be display

  @regression @login
  Scenario Outline: Login with multiple credentials
    When User enters user name "<username>"
    And User enters password "<password>"
    Then User login successfully

    Examples:
      | username | password  |
      | mngr123  | Abc@1234 |
      | mngr456  | Xyz@5678 |