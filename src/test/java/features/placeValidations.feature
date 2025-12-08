Feature: Validating Place API's

  Scenario Outline: Verify if place is being added using AddPlaceAPI
    Given Add place payload with "<name>" , "<language>" and "<address>"
    When user calls "AddPlaceAPI" with "post" http request
    Then API call got success with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"

    Examples:
      | name           | language | address             |
      | Kailash bhawan | French   | Akandakeshari       |
      | Abhishekwa     | English  | Rafiganj University |
