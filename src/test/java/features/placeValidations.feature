Feature: Validating Place API's
# Tagging is the one of the important feature in Cucumber to execute specific test cases
#We can have multiple tags in any scenario

  @AddPlace @Regression
  Scenario Outline: Verify if place is being added using AddPlaceAPI
    Given Add place payload with "<name>" , "<language>" and "<address>"
    When user calls "AddPlaceAPI" with "post" http request
    Then API call got success with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"
    And verify place_id created maps to "<name>" using "GetPlaceAPI"

    Examples:
      | name           | language | address       |
      | Kailash bhawan | French   | Akandakeshari |
    # | Abhishekwa     | English  | Rafiganj University |

  @DeletePlace @Regression
  Scenario: Verify if delete place API is working
    Given Delete Place API Payload
    When user calls "DeletePlaceAPI" with "post" http request
    Then API call got success with status code 200
    And "status" in response body is "OK"
