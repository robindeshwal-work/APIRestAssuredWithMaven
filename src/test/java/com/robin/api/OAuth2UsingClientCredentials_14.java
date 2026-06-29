package com.robin.api;
import POJOSerializationDeserialization.AllCourseDetails;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import static io.restassured.RestAssured.given;
import static utils.ReusableMethods.rawStringToJson;

public class OAuth2UsingClientCredentials_14 {

    public static void main(String[] args) {
        RestAssured.baseURI="https://rahulshettyacademy.com";
        String authResponse=given().log().all()
                .formParams("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
                .formParams("client_secret","erZOWM9g3UtwNRj340YYaK_W")
                .formParams("grant_type","client_credentials")
                .formParams("scope","trust")
                .when().log().all().post("oauthapi/oauth2/resourceOwner/token")
                .asString();

        System.out.println(authResponse);
        JsonPath authJsonResponse=rawStringToJson(authResponse);
        String accessToken=authJsonResponse.get("access_token");
        System.out.println(accessToken);

        String courseResponse=given().log().all()
                .queryParams("access_token",accessToken)
                .when().log().all().get("oauthapi/getCourseDetails")
                .asString();
        System.out.println(courseResponse);

        System.out.println("Getting Data from POJO Classes here");

        AllCourseDetails pojoCourses=given().log().all()
                .queryParams("access_token",accessToken)
                .when().log().all().get("oauthapi/getCourseDetails")
                .as(AllCourseDetails.class);
        System.out.println(pojoCourses.getInstructor());
        System.out.println(pojoCourses.getUrl());
        System.out.println(pojoCourses.getCourses().getWebAutomation().get(0).getCourseTitle());
        System.out.println(pojoCourses.getCourses().getWebAutomation().get(1).getPrice());
    }
}