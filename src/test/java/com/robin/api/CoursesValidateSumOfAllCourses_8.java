package com.robin.api;

import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;
import static resources.CoursesAPIPayloads.*;

public class CoursesValidateSumOfAllCourses_8 {

    @Test
    public void sumOfCourses()
    {
        JsonPath crsJson=coursesPayload();
        int purchaseAmount=crsJson.getInt("dashboard.purchaseAmount");
        int courseCount=crsJson.getInt("courses.size()");
        int sumOfAllPrices=0;
        for(int i=0;i<courseCount;i++)
        {
            int coursePrices=crsJson.getInt("courses["+i+"].price");
            int courseCopies=crsJson.getInt("courses["+i+"].copies");
            int courseAmount=coursePrices*courseCopies;
            System.out.println(courseAmount);
            sumOfAllPrices=sumOfAllPrices+courseAmount;
        }
        System.out.println("Sum of all courses is " +sumOfAllPrices);
        Assert.assertEquals(sumOfAllPrices,purchaseAmount);
    }
}
