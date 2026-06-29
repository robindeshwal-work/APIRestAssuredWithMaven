package com.robin.api;

import io.restassured.path.json.JsonPath;
import static resources.CoursesAPIPayloads.*;

public class CoursesParseComplexJsonGetTitlesPrices_6 {

    public static void main(String[] args) {

        JsonPath crsJson=coursesPayload();
//      Print content or data available in dashboard
        String dashbaord=crsJson.getString("dashboard");
        System.out.println("data available in Dashboard is " +dashbaord);
//      Print Purchase Amount
        int purchaseAmount=crsJson.getInt("dashboard.purchaseAmount");
        System.out.println("Purchase amount is " + purchaseAmount);
        int courseCount=crsJson.getInt("courses.size()");
        System.out.println("count of course in Courses is " + courseCount);
//      crsjson.get() method by default retrieves string, uses it as getString
        String firstCourseTitle=crsJson.get("courses[0].title");
        System.out.println("Title of first course is "+firstCourseTitle);
    }
}