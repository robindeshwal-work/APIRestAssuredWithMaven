package POJOSerializationDeserialization;

import java.util.ArrayList;
import java.util.List;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class SerializeAddPlacesValidation_16 {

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

        RestAssured.baseURI="https://rahulshettyacademy.com/";
        String response=given().log().all()
                .queryParams("key","qaclick123")
                .headers("Content-Type","application/json")
                .body(places)
                .when().post("maps/api/place/add/json").asString();

        System.out.println(response);

    }
}
