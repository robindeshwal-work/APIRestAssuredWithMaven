package stepDefinitions;
import io.cucumber.java.Before;
import java.io.IOException;

public class Hooks {
    @Before("@DeletePlace")
    public void beforeScenario() throws IOException {
        StepDefinition sd = new StepDefinition();
        if(StepDefinition.place_id ==null) {
            sd.add_place_payload_with("Robin Des", "Spices", "Engl");
            sd.user_calls_with_http_request("addPlaceAPI", "POST");
            sd.validateFromResponseWithNameFromAddPlaceAPIRequestUsingPlace_id("Robin Des", "getPlaceAPI");
        }
    }
}
