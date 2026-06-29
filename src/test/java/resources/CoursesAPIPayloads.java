package resources;

import io.restassured.path.json.JsonPath;

public class CoursesAPIPayloads {

    public static JsonPath coursesPayload()
    {
        String courses = "{\n" +
                "  \"dashboard\": {\n" +
                "    \"purchaseAmount\": 910,\n" +
                "    \"website\": \"rahulshettyacademy.com\"\n" +
                "  },\n" +
                "  \"courses\": [\n" +
                "    {\n" +
                "      \"title\": \"Selenium Python\",\n" +
                "      \"price\": 50,\n" +
                "      \"copies\": 6,\n" +
                "      \"details\": {\n" +
                "        \"site\": \"http://rahulshettyacademy.com\"\n" +
                "      }\n" +
                "    },\n" +
                "    {\n" +
                "      \"title\": \"Cypress\",\n" +
                "      \"price\": 40,\n" +
                "      \"copies\": 4\n" +
                "    },\n" +
                "    {\n" +
                "      \"title\": \"RPA\",\n" +
                "      \"price\": 45,\n" +
                "      \"copies\": 10\n" +
                "    }\n" +
                "  ]\n" +
                "}";

        JsonPath courseJson = new JsonPath(courses);
        return courseJson;
    }
}
