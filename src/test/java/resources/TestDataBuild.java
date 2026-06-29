package resources;

import POJOSerializationDeserialization.AddPlaces;
import POJOSerializationDeserialization.Location;

import java.util.ArrayList;
import java.util.List;

public class TestDataBuild {

    public  AddPlaces addPlacePayload()
    {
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
        return places;
    }

    public  AddPlaces addPlacePayloadFromFeatureFile(String name, String address, String language)
    {
        Location loc= new Location();
        AddPlaces places= new AddPlaces();
        loc.setLat(-38.383494);
        loc.setLng(33.427362);
        places.setLocation(loc);
        places.setAccuracy(60);
        places.setName(name);
        places.setPhone_number("6096754677");
        places.setAddress(address);
        places.setWebsite("rahulshettyaceademy.com");
        places.setLanguage(language);
        List<String> myList= new ArrayList<String>();
        myList.add("Shoe Park");
        myList.add("Shop");
        places.setTypes(myList);
        return places;
    }

    public String deletePlacePayload(String placeId)
    {
        String deleteBody="{\n" +
                "    \"place_id\":\""+placeId+"\"\n" +
                "}\n";
        return deleteBody;
    }

}
