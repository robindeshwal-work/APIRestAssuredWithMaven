Feature: Validate Place APIs

  Scenario: Verify if Place is being successfully added using AddPlaceAPI
    Given Add Place payload
    When user calls AddPlaceAPI with post http request
    Then API call got success with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"

  Scenario Outline: Verify if Place is being successfully added using AddPlaceAPI with values from feature file
        Given Add Place payload with "<name>" "<address>" "<language>"
        When user calls AddPlaceAPI with post http request
        Then API call got success with status code 200
        And "status" in response body is "OK"
        And "scope" in response body is "APP"
    Examples:
    | name      | address           | language      |
    | Arjun Tend| Terrazo           | Japanese      |
    | Deepal S  | Spicewood         | Hindi      |

  Scenario: Verify if Place is being successfully deleted using AddPlaceAPI from ENUM class
    Given Add Place payload
    When user calls "addPlaceAPI" with "POST" http request
    Then API call got success with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"

  @AddPlace
  Scenario Outline: Verify if name retrieved from getPlaceAPI matches name in AddPlaceAPI using place_id
    Given Add Place payload with "<name>" "<address>" "<language>"
    When user calls "addPlaceAPI" with "POST" http request
    Then API call got success with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"
    And validate "<name>" from "getPlaceAPI" response with name from AddPlaceAPI request using place_id
    Examples:
      | name      | address           | language      |
      | Arjun Tend| Terrazo           | Japanese      |
      | Deepal S  | Spicewood         | Hindi         |

  @DeletePlace
  Scenario: Verify if place is deleted successfully using place_id
    Given Delete place paylaod
    When user calls "deletePlaceAPI" with "DELETE" http request
    Then API call got success with status code 200
    And "status" in response body is "OK"

