package maps;

import com.github.javafaker.Faker;
import maps.payloads.GoogleAPIPayload;
import maps.pojos.Location;
import maps.pojos.PlacePojo;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PojoTest {

    @Test
    public void createPlaceTest(){
        baseURI = "https://rahulshettyacademy.com";

        Location location=new Location();
        location.setLat(-38.383494);
        location.setLng(33.427362);

        PlacePojo placePojo=new PlacePojo();
        placePojo.setAccuracy(50);
        placePojo.setName("Richa house to delete");
        placePojo.setPhone_number("9888232323");
        placePojo.setAddress("my test address");
        placePojo.setTypes(Arrays.asList(new String[]{"test1","test2"}));
        placePojo.setWebsite("http://google.com");
        placePojo.setLanguage("French-IN");
        placePojo.setLocation(location);

        String addPlaceResponse=given().log().all().queryParam("key","qaclick123")
                .header("Content-Type","application/json")
                .body(placePojo)
                .when().post("/maps/api/place/add/json")
                .then().log().all().assertThat().statusCode(200).body("scope",equalTo("APP"))
                .header("server" , "Apache/2.4.52 (Ubuntu)").extract().response().asString();
    }
}
