package maps.tests;


import com.github.javafaker.Faker;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import maps.payloads.GoogleAPIPayload;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Demo {

    public static void main(String[] args) {
        //given - all input details
        //when - submit
        //then - validate

        //Validate if Add Place API is working as expected

        baseURI = "https://rahulshettyacademy.com";

        Map<String,String> map = new HashMap<>();

        Faker faker = new Faker();
        String name=faker.name().fullName();
        String email = faker.internet().emailAddress();
        String address=faker.address().streetName();
        String phoneNumber = faker.number().digits(10);
        map.put("name",name);
        map.put("address",address);
        map.put("phoneNum",phoneNumber);
        String addPlaceResponse=given().log().all().queryParam("key","qaclick123")
                .header("Content-Type","application/json")
                .body(GoogleAPIPayload.createPlace(map))
                .when().post("/maps/api/place/add/json")
                .then().assertThat().statusCode(200).body("scope",equalTo("APP"))
                .header("server" , "Apache/2.4.52 (Ubuntu)").extract().response().asString();

        System.out.println("The response is "+addPlaceResponse);

        JsonPath jsonPath=new JsonPath(addPlaceResponse);
        String placeId = jsonPath.getString("place_id");

        System.out.println("The place id created is "+placeId);


        //Calling the Get Place API
        String getPlaceResponse = given().queryParam("place_id", placeId).queryParam("key","qaclick123")
                .log().all()
                .when()
                .get("/maps/api/place/get/json")
                .then()
                .log().all()
                .statusCode(200).extract().response().asString();

        JsonPath getResponsePath=new JsonPath(getPlaceResponse);
        String getResponseAddress = getResponsePath.getString("address");

        Assert.assertEquals(getResponseAddress, address);

        //Update Place API

        String updatePlaceResponse=given().log().all()
                .queryParam("key" , "qaclick123")
                .header("Content-Type",ContentType.JSON)
                .body("{\n" +
                        "\"place_id\":\""+placeId+"\",\n" +
                        "\"address\":\"Richa Kathuria address here\",\n" +
                        "\"key\":\"qaclick123\"\n" +
                        "}\n")
                .when()
                .put("/maps/api/place/update/json")
                .then().log().all()
                .assertThat().statusCode(200).extract().response().asString();

        getPlaceResponse = given().queryParam("place_id", placeId).queryParam("key","qaclick123")
                .log().all()
                .when()
                .get("/maps/api/place/get/json")
                .then()
                .log().all()
                .statusCode(200).extract().response().asString();

         getResponsePath=new JsonPath(getPlaceResponse);
         getResponseAddress = getResponsePath.getString("address");

        Assert.assertEquals(getResponseAddress, "Richa Kathuria address here");


        //Delete API call
        given().log().all()
                .queryParam("key" , "qaclick123")
                .header("Content-Type",ContentType.JSON)
                .body("{\n" +
                        "    \"place_id\":\""+placeId+"\"\n" +
                        "}\n")
                .when()
                .delete("/maps/api/place/delete/json?key")
                .then()
                .log().all()
                .assertThat().statusCode(200);


        //Call Get API to verify if the place has been deleted.

        getPlaceResponse = given().queryParam("place_id", placeId).queryParam("key","qaclick123")
                .log().all()
                .when()
                .get("/maps/api/place/get/json")
                .then()
                .log().all()
                .statusCode(404).extract().response().asString();

        getResponsePath=new JsonPath(getPlaceResponse);
        String getResponseMsg = getResponsePath.getString("msg");

        Assert.assertEquals(getResponseMsg,"Get operation failed, looks like place_id  doesn't exists");

    }

}
