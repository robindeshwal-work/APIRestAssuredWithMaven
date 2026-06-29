package com.robin.api;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;
import static resources.MapsAPIPayloads.*;

public class MapsAPIRetriveBodyFromResources_2 {

    public static void main(String[] args) {
        RestAssured.baseURI="https://rahulshettyacademy.com";
        given().log().all().queryParam("key","qaclick123")
                .header("Content-Type","application/json")
                .body(AddPlace())
                .when().post("maps/api/place/add/json")
                .then().log().all()
                .assertThat().statusCode(200)
                .header("Server","Apache/2.4.52 (Ubuntu)")
                .body("scope", equalTo("APP"));
    }
}