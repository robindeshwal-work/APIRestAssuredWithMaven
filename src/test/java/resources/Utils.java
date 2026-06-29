package resources;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.io.*;
import java.util.Properties;

public class Utils {

    static RequestSpecification reqSpec;
    ResponseSpecification respSpec;
//    JsonPath js;

    public RequestSpecification requestSpecifications() throws IOException {
        PrintStream print= new PrintStream(new FileOutputStream("Logging.txt", true));
        print.println("\n================ New API Scenario Started ================");
        print.println("Execution Time: " + java.time.LocalDateTime.now());
        reqSpec=new RequestSpecBuilder()
            .setBaseUri(getGlobalValue("baseUrl"))
//                .setBaseUri("https://rahulshettyacademy.com/")
//            .addHeader("Content-Type","application/json")
//            .addQueryParam("key","qaclick123")
                .addQueryParam("key", getGlobalValue("key"))
                .addFilter(RequestLoggingFilter.logRequestTo(print))
                .addFilter(ResponseLoggingFilter.logResponseTo(print))
//            .setContentType(ContentType.JSON)
                .build();
        return reqSpec;
    }

    public ResponseSpecification responseSpecifications() {
        respSpec = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON).build();

        return respSpec;
    }

    public static String getGlobalValue(String key) throws IOException {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/java/resources/global.properties");
        prop.load(fis);
        return prop.getProperty(key);
    }

    public String getJsonPathValues(Response response, String key)
    {
        String resp=response.asString();
        JsonPath js = new JsonPath(resp);
        String keyValue=js.get(key).toString();
        return keyValue;
    }
}
