package com.robin.api;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;
import static resources.MapsAPIPayloads.*;

public class MapsAPIAddPlaceAndUpdateAddress_3 {

    public static void main(String[] args) {
        RestAssured.baseURI="https://rahulshettyacademy.com";
        String response=given().log().all().queryParam("key","qaclick123")
                .header("Content-Type","application/json")
                .body(AddPlace())
                .when().post("maps/api/place/add/json")
                .then()
                .assertThat().statusCode(200)
                .header("Server","Apache/2.4.52 (Ubuntu)")
                .body("scope", equalTo("APP")).extract().response().asString();

        System.out.println(response);
        JsonPath jp= new JsonPath(response);
        String placeId=jp.getString("place_id");
        System.out.println(placeId);

//        Update Address using PUT endpoint
        given().log().all().queryParam("key","qaclick123").header("Content-Typ","application/json\n")
                .body("{\n" +
                        "\"place_id\":\""+placeId+"\",\n" +  // To pass a variable inside a string, we should give "+variableName+"
                        "\"address\":\"70 winter walk, USA robin 4\",\n" +
                        "\"key\":\"qaclick123\"\n" +
                        "}\n")
                .when().put("maps/api/place/update/json")
                .then().log().all().assertThat().statusCode(200).body("msg",equalTo("Address successfully updated"));
    }
}