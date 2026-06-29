package com.robin.api;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;
import static resources.MapsAPIPayloads.*;
import static utils.ReusableMethods.rawStringToJson;

public class MapsAPIGetConvertedJsonFromStringFromReusableMethods_5 {

    public static void main(String[] args) {
        RestAssured.baseURI="https://rahulshettyacademy.com";
        String addPlaceResponse=given().log().all().queryParam("key","qaclick123")
                .header("Content-Type","application/json")
                .body(AddPlace())
                .when().post("maps/api/place/add/json")
                .then()
                .assertThat().statusCode(200)
                .header("Server","Apache/2.4.52 (Ubuntu)")
                .body("scope", equalTo("APP")).extract().response().asString();

        JsonPath jsonResponseOfAddPlace=rawStringToJson(addPlaceResponse);
        String placeId=jsonResponseOfAddPlace.getString("place_id");
        System.out.println(placeId);

//      Update Address using PUT endpoint
        String updatedAddress ="8617 Spicewood Springs, Apt 167";
        given().log().all().queryParam("key","qaclick123").header("Content-Typ","application/json\n")
                .body("{\n" +
                        "\"place_id\":\""+placeId+"\",\n" +  // To pass a variable inside a string, we should give "+variableName+"
                        "\"address\":\""+updatedAddress+"\",\n" +
                        "\"key\":\"qaclick123\"\n" +
                        "}\n")
//                .body(UpdatePlace())
                .when().put("maps/api/place/update/json")
                .then().log().all().assertThat().statusCode(200).body("msg",equalTo("Address successfully updated"));

//    Retrieve Newly Added place using GetPlace API and validate if address has been updated successfully
                String getPlaceResponse = given().log().all()
                .queryParams("key","qaclick123","place_id",placeId)
                .when().get("maps/api/place/get/json")
                .then().log().all().assertThat().statusCode(200)
                .body("address",equalTo(updatedAddress))
                .extract().response().asString();

        JsonPath jsonResponseOfGetPlace=rawStringToJson(getPlaceResponse);
         String actualAddress=jsonResponseOfGetPlace.getString("address");
         System.out.println(actualAddress);
//       Assert.assertEquals is a TestNG assertion to validate expected value with Actual value
        Assert.assertEquals(updatedAddress,actualAddress);
    }
}