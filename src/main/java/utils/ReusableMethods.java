package utils;

import io.restassured.path.json.JsonPath;

public class ReusableMethods {

    public static JsonPath rawStringToJson(String response)
    {
        JsonPath jp=new JsonPath(response);
        return jp;
    }
}
