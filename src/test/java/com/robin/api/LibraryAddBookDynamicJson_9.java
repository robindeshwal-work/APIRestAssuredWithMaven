package com.robin.api;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import static resources.LibraryAPIPayloads.*;
import static utils.ReusableMethods.rawStringToJson;

public class LibraryAddBookDynamicJson_9 {

    @Test
    public void dynamicJsonAddBook() {
        String addBookBody=addBookPayload("RestA", "01");
        RestAssured.baseURI="http://216.10.245.166";
        String addBookResponse=given().log().all().header("Content-Type","application/json\n")
                .body(addBookBody)
                .when().post("Library/Addbook.php")
                .then().log().all().assertThat().statusCode(200)
                .extract().response().asString();

        JsonPath addBookJsonResponse = rawStringToJson(addBookResponse);
        String id=addBookJsonResponse.get("ID");
        System.out.println(id);
    }
}
