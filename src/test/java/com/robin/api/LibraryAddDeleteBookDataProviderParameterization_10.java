package com.robin.api;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static resources.LibraryAPIPayloads.*;
import static utils.ReusableMethods.rawStringToJson;

public class LibraryAddDeleteBookDataProviderParameterization_10 {
    @Test(dataProvider="booksData")
    public void addBookUsingParameterization(String isbn, String aisle) {
        String addBookBody=addBookPayload(isbn, aisle);
        RestAssured.baseURI="http://216.10.245.166";
        String addBookResponse=given().log().all().header("Content-Type","application/json")
                .body(addBookBody)
                .when().post("Library/Addbook.php")
                .then().log().all().assertThat().statusCode(200)
                .extract().response().asString();

        JsonPath addBookJsonResponse = rawStringToJson(addBookResponse);
        String id=addBookJsonResponse.get("ID");
        System.out.println("Newly created book id is " +id);
        String msg=addBookJsonResponse.get("Msg");
        Assert.assertEquals(msg,"successfully added");

//        Delete the same book after creating it
        String deleteBookBody=deleteBookPayload(id);
        System.out.println("Delete book payload is " +deleteBookBody);

        RestAssured.baseURI="http://216.10.245.166";
        String deleteBookResponse=given().log().all().header("Content-Type","application/json")
                .body(deleteBookBody)
                .when().delete("Library/DeleteBook.php")
                .then().log().all().assertThat().statusCode(200)
                .extract().response().asString();

        System.out.println("Delete book response is " +deleteBookResponse);
        JsonPath deleteBookJsonResponse = rawStringToJson(deleteBookResponse);
        String deleteMsg=deleteBookJsonResponse.getString("msg");
        Assert.assertEquals(deleteMsg,"book is successfully deleted");
    }

    @DataProvider (name="booksData")
    public Object[][] getBookData()
    {
        Object[][] obj= { {"JavaM","116"},
                {"PythonM","216"},
                {"dotnetM","316"} };
        return obj;
//        OR we can skip object Initialization and directly retrun object as below
//        return new Object [][] { {"JavaD","104"},
//                {"PythonD","204"},
//                {"dotnetD","304"} };
    }
}