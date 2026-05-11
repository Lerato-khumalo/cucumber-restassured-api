Feature: User API Operations

  Background:
    Given the base URI is "https://reqres.in/api"

  Scenario: Retrieve user and print details
    When I send a GET request to "/users/2"
    Then the response status code should be 200
    And I print the first name from the response
    And I print the URL from the response

  Scenario: Update user email
    Given I have the payload:
      """
      { "email": "Klerato43@gmail.com" }
      """
    When I send a PUT request to "/users/2"
    Then the response status code should be 200
    And I print the updated email from the response

  Scenario: Delete user last name
    Given I have the payload:
      """
      { "last_name": "" }
      """
    When I send a PUT request to "/users/2"
    Then the response status code should be 200
    And I print the last name from the response
