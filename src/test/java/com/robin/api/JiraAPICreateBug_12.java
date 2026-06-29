package com.robin.api;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static utils.ReusableMethods.rawStringToJson;

public class JiraAPICreateBug_12 {

    public static void main(String[] args) {

        RestAssured.baseURI="https://robindeshwal1288-teams.atlassian.net/";
        String auth="Basic cm9iaW5kZXNod2FsMTI4OEBnbWFpbC5jb206QVRBVFQzeEZmR0YwM1NVd2V5VlVlLVF6cmp1eWRzTEc4QjlqYTc4YWhxWlkxdzRibUtLUGlSamUyYTF1eTVvajJnX3Q5dl9wMFRiT3o3Qk1SZXNRWl9tNUx1b001RzJtUjNnbjZSRWI1R2lJdmlxbDhZeUs3UlBCdXhyeVBOdENRTk5yb2NabTdXVzMxSzE2SU5OZHlCcVVXZjBuTC1EUmtYZjVpTy16Vkp2SEdqcVViTy1kYkpBPUUxMTVFQTgw";
        String addBugResponse=given().log().all()
                .headers("Content-Type","application/json","Authorization",auth)
                .body("{\n" +
                        "    \"fields\": {\n" +
                        "        \"project\": {\n" +
                        "            \"key\": \"SCRUM\"\n" +
                        "        },\n" +
                        "        \"summary\": \"Links on Transactions tab are not working-Automation.\",\n" +
                        "        \"description\": \"Creating of an issue  Automation create for UI overlapping names using the REST API\",\n" +
                        "        \"issuetype\": {\n" +
                        "            \"name\": \"Bug\"\n" +
                        "        }\n" +
                        "    }\n" +
                        "}")
                .when().post("rest/api/2/issue/")
                .then().assertThat().statusCode(201).extract().response().asString();

        System.out.println("Create bug response is below");
        System.out.println(addBugResponse);
        JsonPath addBookJsonResponse = rawStringToJson(addBugResponse);
        String issueId=addBookJsonResponse.get("id");
        System.out.println("Extracted id for created bug is " + issueId);
    }
}
