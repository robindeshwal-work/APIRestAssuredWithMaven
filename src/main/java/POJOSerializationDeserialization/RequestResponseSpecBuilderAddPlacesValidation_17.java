package POJOSerializationDeserialization;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import java.util.ArrayList;
import java.util.List;
import static io.restassured.RestAssured.*;

public class RequestResponseSpecBuilderAddPlacesValidation_17 {

    public static void main(String[] args) {
        Location loc= new Location();
        AddPlaces places= new AddPlaces();
        loc.setLat(-38.383494);
        loc.setLng(33.427362);
        places.setLocation(loc);
        places.setAccuracy(60);
        places.setName("Robin Deshwal");
        places.setPhone_number("6096754677");
        places.setAddress("8617 spicewood Springs rd");
        places.setWebsite("rahulshettyaceademy.com");
        places.setLanguage("English");
        List<String> myList= new ArrayList<String>();
        myList.add("Shoe Park");
        myList.add("Shop");
        places.setTypes(myList);

        RequestSpecification reqSpec=new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com/")
                .addHeader("Content-Type","application/json")
                .addQueryParam("key","qaclick123")
                .setContentType(ContentType.JSON).build();

        ResponseSpecification respSpec=new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON).build();

        RequestSpecification reqst=given().spec(reqSpec).body(places);
        Response response=reqst.when().post("maps/api/place/add/json").then().spec(respSpec).extract().response();
        String respString=response.asString();
        System.out.println(respString);
    }
}