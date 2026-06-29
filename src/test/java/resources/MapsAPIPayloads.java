package resources;

public class MapsAPIPayloads {

    public static String AddPlace()
    {
        String AddBody = "{\n" +
                "    \"location\": {\n" +
                "        \"lat\": -38.383494,\n" +
                "        \"lng\": 33.427362\n" +
                "    },\n" +
                "    \"accuracy\": 50,\n" +
                "    \"name\": \"Frontline house Robin 3\",\n" +
                "    \"phone_number\": \"(+91) 983 893 3937\",\n" +
                "    \"address\": \"29, side layout, cohen 09\",\n" +
                "    \"types\": [\n" +
                "        \"shoe park\",\n" +
                "        \"shop\"\n" +
                "    ],\n" +
                "    \"website\": \"http://google.com\",\n" +
                "    \"language\": \"French-IN\"\n" +
                "}";
            return AddBody;
    }

    public static String UpdatePlace()
    {
        String updateBody = "{\n" +
                "\"place_id\":\"d8a6a503605f343b0e238c2bd5094a31\",\n" +
                "\"address\":\"70 winter walk, USA robin 4\",\n" +
                "\"key\":\"qaclick123\"\n" +
                "}\n";
        return updateBody;
    }
}
