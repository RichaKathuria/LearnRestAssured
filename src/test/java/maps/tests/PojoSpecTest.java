package maps.tests;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import maps.pojos.Location;
import maps.pojos.PlacePojo;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Arrays;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PojoSpecTest {

        RequestSpecification req = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .addQueryParam("key","qaclick123")
                .addHeader("Content-Type","application/json").build();


        ResponseSpecification responseSpecification=new ResponseSpecBuilder()
            .expectContentType(ContentType.JSON)
            .build();


    @Test
    public void createPlaceTest(){

        String address = "My Sweet Home";
        PlacePojo placePojo = getPlacePojo(address);

        String addPlaceResponse=given().log().all()
                .spec(req)
                .body(placePojo)
                .when().post("/maps/api/place/add/json")
                .then()
                .spec(responseSpecification)
                .log().all().assertThat().statusCode(200).body("scope",equalTo("APP"))
                .header("server" , "Apache/2.4.52 (Ubuntu)").extract().response().asString();


        JsonPath pathAddPlace = new JsonPath(addPlaceResponse);
        String placeId=pathAddPlace.getString("place_id");

        String getPlaceResponse = given()
                .spec(req)
                .queryParam("place_id", placeId)
                .log().all()
                .when()
                .get("/maps/api/place/get/json")
                .then()
                .spec(responseSpecification)
                .log().all()
                .statusCode(200).extract().response().asString();

        JsonPath getResponsePath=new JsonPath(getPlaceResponse);
        String getResponseAddress = getResponsePath.getString("address");

        Assert.assertEquals(getResponseAddress, address);
    }

    private static PlacePojo getPlacePojo(String address) {
        Location location=new Location();
        location.setLat(-38.383494);
        location.setLng(33.427362);

        PlacePojo placePojo=new PlacePojo();
        placePojo.setAccuracy(50);
        placePojo.setName("This is my test name");
        placePojo.setPhone_number("9888232323");
        placePojo.setAddress(address);
        placePojo.setTypes(Arrays.asList(new String[]{"test1","test2"}));
        placePojo.setWebsite("http://google.com");
        placePojo.setLanguage("French-IN");
        placePojo.setLocation(location);
        return placePojo;
    }
}
