package com.robin.api;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import java.io.File;
import static io.restassured.RestAssured.given;
import static utils.ReusableMethods.rawStringToJson;

public class JiraAPICreateBugAndAddAttachment_13 {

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
                        "        \"summary\": \"Links on MM Tab  tab are not working-Automation.\",\n" +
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
        JsonPath addBugJsonResponse = rawStringToJson(addBugResponse);
        String issueId=addBugJsonResponse.get("id");
        System.out.println("Extracted id for created bug is " + issueId);

        // Add attachment to the bug
        String addAttachmentResponse=given()
                .headers("X-Atlassian-Token","no-check","Authorization",auth)
                .pathParam("key",issueId)
                .multiPart("file", new File("C:\\Robin\\Automation_study_docs\\API_automation\\API Resources_documentation\\Test_images\\Test Image2.png"))
                .when().post("rest/api/2/issue/{key}/attachments")
                .then().assertThat().statusCode(200).extract().response().asString();

        System.out.println("Add attachment response is below");
        System.out.println(addAttachmentResponse);
        JsonPath addAttachmentJsonResponse = rawStringToJson(addAttachmentResponse);
        String fileName=addAttachmentJsonResponse.get("[0].filename");
        System.out.println("Extracted file name for attachment is " + fileName);
        Assert.assertEquals(fileName,"Test Image2.png");
    }
}
