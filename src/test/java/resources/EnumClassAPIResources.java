package resources;

public enum EnumClassAPIResources {
    addPlaceAPI("maps/api/place/add/json"),
    getPlaceAPI("maps/api/place/get/json"),
    updatePlaceAPI("maps/api/place/update/json"),
    deletePlaceAPI("maps/api/place/delete/json");
    private String resource;

    EnumClassAPIResources(String resource)
    {
        this.resource =resource;
    }

    public String getResource()
    {
        return resource;
    }
}