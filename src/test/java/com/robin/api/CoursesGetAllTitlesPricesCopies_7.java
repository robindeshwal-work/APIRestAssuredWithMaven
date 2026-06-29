package com.robin.api;
import io.restassured.path.json.JsonPath;
import static resources.CoursesAPIPayloads.*;

public class CoursesGetAllTitlesPricesCopies_7 {

    public static void main(String[] args) {
        JsonPath crsJson=coursesPayload();
        int courseCount=crsJson.getInt("courses.size()");
        for(int i=0;i<courseCount;i++) {
            String courseTitles = crsJson.get("courses[" + i + "].title");
            System.out.println(courseTitles);
            System.out.println(crsJson.getInt("courses[" + i + "].price"));

        }
        for(int i=0;i<courseCount;i++) {
            String courseTitles = crsJson.get("courses[" + i + "].title");
            if(courseTitles.equals("Cypress"))
            {
                System.out.println("Number of copies for Cypress is " + crsJson.getInt("courses["+i+"].copies"));
                break;
            }
        }
    }
}
