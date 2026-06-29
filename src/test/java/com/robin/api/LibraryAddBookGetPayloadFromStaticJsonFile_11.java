package com.robin.api;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;
import static utils.ReusableMethods.rawStringToJson;

public class LibraryAddBookGetPayloadFromStaticJsonFile_11 {

    @Test
    public void readPayloadFromJsonFile() throws IOException {
//        String addbodyFromJsonFile=new String(Files.readAllBytes(Paths.get("src/test/java/resources/AddBook.json")));
//       In Java 11 Onwards, we can use method Files.readString as below, which is much cleaner
        String addbodyFromJsonFile=Files.readString(Paths.get("src/test/java/resources/AddBook.json"));
        System.out.println(addbodyFromJsonFile);
        RestAssured.baseURI="http://216.10.245.166";
        String addBookResponse=given().log().all().header("Content-Type","application/json\n")
                .body(addbodyFromJsonFile)
                .when().post("Library/Addbook.php")
                .then().log().all().assertThat().statusCode(200)
                .extract().response().asString();
        JsonPath addBookJsonResponse = rawStringToJson(addBookResponse);
        String id=addBookJsonResponse.get("ID");
        System.out.println(id);
        String msg=addBookJsonResponse.get("Msg");
        Assert.assertEquals(msg,"successfully added");
    }
}