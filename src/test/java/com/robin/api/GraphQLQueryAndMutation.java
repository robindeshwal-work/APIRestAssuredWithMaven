package com.robin.api;

import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import static io.restassured.RestAssured.*;

public class GraphQLQueryAndMutation {

    public static void main(String[] args) {
//        If you want to pass any GraphQL variable, store the value of that GraphQL
//        Variable in a java variable, and pass that variable in JsonBody.

        String queryPayload = "{ \"query\": \"{ characters(filters: {name: \\\"Rahul\\\"}) { info { count } result { name type } } }\" }";
        String queryResponse=given().log().all().header("Content-Type","application/json").body(queryPayload)
                .when().post("https://rahulshettyacademy.com/gq/graphql")
                .then().log().all().assertThat().statusCode(200).extract().response().asString();

        System.out.println(queryResponse);
        JsonPath js = new JsonPath(queryResponse);
        int count=js.getInt("data.characters.info.count");
        System.out.println(count);
        Assert.assertEquals(count,83);

        String mutationPayload = "{ \"query\": \"mutation($locationName:String!){ createLocation(location: {name: $locationName, type: \\\"cont\\\", dimension: \\\"South\\\"}) { id } }\", \"variables\": { \"locationName\": \"Rahul\" } }";        String mutationResponse=given().log().all().header("Content-Type","application/json").body(mutationPayload)
                .when().post("https://rahulshettyacademy.com/gq/graphql")
                .then().log().all().assertThat().statusCode(200).extract().response().asString();
        System.out.println(mutationResponse);


    }
}
