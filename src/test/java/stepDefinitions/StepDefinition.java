package stepDefinitions;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.io.IOException;

import static io.restassured.RestAssured.*;

import io.cucumber.java.en.*;
import org.testng.Assert;
import resources.EnumClassAPIResources;
import resources.TestDataBuild;
import resources.Utils;
//import static org.junit.Assert.*;

public class StepDefinition extends Utils {

    RequestSpecification reqst;
//    RequestSpecification getReqst;
    ResponseSpecification respSpec;
    Response response;
    static String place_id;

    TestDataBuild data = new TestDataBuild();
    @Given("Add Place payload")
    public void add_place_payload() throws IOException {
        reqst=given().spec(requestSpecifications()).contentType(ContentType.JSON)
                .body(data.addPlacePayload());
    }

    @Given("Add Place payload with {string} {string} {string}")
    public void add_place_payload_with(String name, String address, String language) throws IOException {
        reqst=given().spec(requestSpecifications()).contentType(ContentType.JSON)
                .body(data.addPlacePayloadFromFeatureFile(name,address,language ));
    }

    @When("user calls AddPlaceAPI with post http request")
    public void user_calls_add_place_api_with_post_http_request() {
        response=reqst.when().post("maps/api/place/add/json")
                .then().spec(responseSpecifications())
                .extract().response();
    }

    @When("user calls {string} with {string} http request")
    public void user_calls_with_http_request(String resource, String httpMethod) {
//      In below step EnumClassAPIResources.valueOf(resource), constructor of EnumClassAPIResources
//      will be called with value of resource, this value of resource will be requested in feature file,
//      and value of resource will be retrieved from Enum class
        EnumClassAPIResources resourcesAPI = EnumClassAPIResources.valueOf(resource);
        System.out.println(resourcesAPI.getResource());
        if(httpMethod.equalsIgnoreCase("POST"))
        {
            response=reqst.when().post(resourcesAPI.getResource());
            place_id=getJsonPathValues(response,"place_id");
            System.out.println("Place id after executing post call is " + place_id);
        }
        else if(httpMethod.equalsIgnoreCase("GET"))
        {
            response=reqst.when().get(resourcesAPI.getResource());
        }

        else if(httpMethod.equalsIgnoreCase("DELETE"))
        {
            response=reqst.when().delete(resourcesAPI.getResource());
        }

    }
    @Then("API call got success with status code {int}")
    public void api_call_got_success_with_status_code(Integer int1) {
        Assert.assertEquals(response.getStatusCode(),200);
    }
    @Then("{string} in response body is {string}")
    public void in_response_body_is(String keyVal, String expectedValue) {
//        String stringResponse=response.asString();
//        JsonPath js = new JsonPath(stringResponse);
//        js.get(keyVal);
//        js.get(expectedValue);
        Assert.assertEquals(getJsonPathValues(response,keyVal),expectedValue);
    }

    @And("validate {string} from {string} response with name from AddPlaceAPI request using place_id")
    public void validateFromResponseWithNameFromAddPlaceAPIRequestUsingPlace_id(String expectedName, String resource) throws IOException {
        reqst=given().spec(requestSpecifications()).queryParam("place_id",place_id);
        user_calls_with_http_request(resource, "GET");
        String actualName=getJsonPathValues(response,"name").toString();
        System.out.println("Actual name from GetPlaceAPi response is " + actualName + " and expected name is " + expectedName);
        Assert.assertEquals(actualName,expectedName);
    }

    @Given("Delete place paylaod")
    public void deletePlacePaylaod() throws IOException {
        reqst= given().spec(requestSpecifications()).contentType(ContentType.JSON)
                .body(data.deletePlacePayload(place_id));

    }
}
