package com.robin.api;

import POJOSerializationDeserialization.ECommerceLoginRequest;
import POJOSerializationDeserialization.ECommerceLoginResponse;
import POJOSerializationDeserialization.ECommerceOrderDetail;
import POJOSerializationDeserialization.ECommerceOrders;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.*;
import org.testng.Assert;

import java.io.File;
import java.util.*;

import static io.restassured.RestAssured.*;

public class ECommerceEnd2EndValidation_18 {

    public static void main(String[] args) {

        ECommerceLoginRequest ecomLogin= new ECommerceLoginRequest();
        ecomLogin.setUserEmail("robindeshwal1288@gmail.com");
        ecomLogin.setUserPassword("Robin@123");

//        Create Authorization Token
        RequestSpecification req= new RequestSpecBuilder()
                .setBaseUri("https://www.rahulshettyacademy.com")
                .setContentType(ContentType.JSON)
                .setBody(ecomLogin).build();

        RequestSpecification reqLogin = given().spec(req);
        ECommerceLoginResponse loginResponse=reqLogin.when().post("/api/ecom/auth/login")
                .then().log().all().extract().response()
                .as(ECommerceLoginResponse.class);
        System.out.println("token is " + loginResponse.getToken());
        String token =loginResponse.getToken();
        System.out.println("user id is " + loginResponse.getUserId());
        String userId =loginResponse.getUserId();

//        Create a new Product
        RequestSpecification ecomSpec= new RequestSpecBuilder()
                .setBaseUri("https://www.rahulshettyacademy.com")
                .addHeader("Authorization",token).build();

        RequestSpecification ecomRequest=given().spec(ecomSpec);
        String response= ecomRequest.param("productName","Lenovo Laptop New 5")
                        .param("productAddedBy",userId)
                        .param("productCategory","Electronics")
                        .param("productSubCategory","Laptops")
                        .param("productPrice", 10000)
                        .param("productDescription", "Lenovo IdeaPad Laptop")
                        .param("productFor","Adults")
                        .multiPart("productImage", new File("C:\\Robin\\Automation_study_docs\\API_automation\\API Resources_documentation\\Test_images\\Test Image2.png"))
                        .when().post("/api/ecom/product/add-product")
                        .then().log().all().extract().response().asString();

          JsonPath js = new JsonPath(response);
          String productId= js.getString("productId");
        System.out.println("Product id is " + productId);

//    Create an Order
      ECommerceOrderDetail ECommerceOrderDetail = new ECommerceOrderDetail();
        ECommerceOrderDetail.setCountry("India");
        ECommerceOrderDetail.setProductOrderedId(productId);

        List<ECommerceOrderDetail> ECommerceOrderDetailList = new ArrayList<ECommerceOrderDetail>();
        ECommerceOrderDetailList.add(ECommerceOrderDetail);

      ECommerceOrders orders = new ECommerceOrders();
      orders.setOrders(ECommerceOrderDetailList);

        RequestSpecification ecomSpecOrders= new RequestSpecBuilder()
                .setBaseUri("https://www.rahulshettyacademy.com").setContentType(ContentType.JSON)
                .addHeader("Authorization",token).build();

        RequestSpecification ecomOrder=given().log().all().spec(ecomSpecOrders);
        String orderResponse=ecomOrder.body(orders)
                .when().post("api/ecom/order/create-order")
                .then().log().all().extract().response().asString();

        System.out.println(orderResponse);

        RequestSpecification ecomDeleteProduct= new RequestSpecBuilder()
                .setBaseUri("https://www.rahulshettyacademy.com")
                .addHeader("Authorization",token).build();

        String deleteResponse=given().log().all().spec(ecomDeleteProduct)
                .relaxedHTTPSValidation()
                .pathParam("product_id",productId)
                .when().delete("api/ecom/product/delete-product/{product_id}")
                .then().log().all().extract().response().asString();

        JsonPath deleteJs=new JsonPath(deleteResponse);
        String message = deleteJs.get("message");
        Assert.assertEquals(message,"Product Deleted Successfully");
    }
}
