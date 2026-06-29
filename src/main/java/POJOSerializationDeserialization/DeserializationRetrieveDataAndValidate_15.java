package POJOSerializationDeserialization;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;
import static utils.ReusableMethods.rawStringToJson;

public class DeserializationRetrieveDataAndValidate_15 {

    public static void main(String[] args) {
        RestAssured.baseURI="https://rahulshettyacademy.com";
        String authResponse=given()
                .formParams("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
                .formParams("client_secret","erZOWM9g3UtwNRj340YYaK_W")
                .formParams("grant_type","client_credentials")
                .formParams("scope","trust")
                .when().post("oauthapi/oauth2/resourceOwner/token")
                .asString();

        System.out.println(authResponse);
        JsonPath authJsonResponse=rawStringToJson(authResponse);
        String accessToken=authJsonResponse.get("access_token");
        System.out.println(accessToken);

        System.out.println("Getting Data from POJO Classes here");

        AllCourseDetails pojoCourses=given()
                .queryParams("access_token",accessToken)
                .when().get("oauthapi/getCourseDetails")
                .as(AllCourseDetails.class);

        System.out.println("Name of instructor is " +pojoCourses.getInstructor());
        System.out.println("Url of Rahul Shetty course is " +pojoCourses.getUrl());
        System.out.println("Course title of 1st course of web automation is " + pojoCourses.getCourses().getWebAutomation().get(0).getCourseTitle());
        System.out.println("price of 2nd course of web automation is " + pojoCourses.getCourses().getWebAutomation().get(1).getPrice());
        List<API> apiCourses = pojoCourses.getCourses().getApi();

//        Print the price of Api Course SoapUI Webservices testing
        for(int i=0;i<apiCourses.size();i++)
            if(apiCourses.get(i).getCourseTitle().equals("SoapUI Webservices testing"))
            {
                System.out.println("course price of SoapUI Webservices testing " +apiCourses.get(i).getPrice());
            }

//        Print all course titles of Web Automation
        List<WebAutomation> webCourses=pojoCourses.getCourses().getWebAutomation();
        for(int i=0;i<webCourses.size();i++)
        {
            System.out.println(webCourses.get(i).getCourseTitle());
        }

//        Validate expected course titles of web Automation with actual course titles
        String[] courseTitles={"Selenium Webdriver Java","Cypress","Protractor"};
        System.out.println("Course titles of first Web course is " + courseTitles[0]);
        List<String> expectedCourseTitles= Arrays.asList(courseTitles);

        ArrayList<String> actualCourseTitles= new ArrayList<String>();
        for(int i=0;i<webCourses.size();i++)
        {
            actualCourseTitles.add(webCourses.get(i).getCourseTitle());
        }

        Assert.assertEquals(actualCourseTitles,expectedCourseTitles);

    }
}