package oauthpractice;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.RestAssured.*;


public class Tests {

    @Test
    public void getCoursesTest(){
        //given
        //when
        //then

        RestAssured.baseURI="https://rahulshettyacademy.com";

        String authResponse =
                given()
                .log().all()
                .formParam("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
                .formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
                .formParam("grant_type","client_credentials")
                .formParam("scope","trust")
                .when().post("oauthapi/oauth2/resourceOwner/token")
                .then().log().all()
                .assertThat().statusCode(200)
                .extract().response().asString();

        JsonPath jsonPath=new JsonPath(authResponse);
        String authToken = jsonPath.getString("access_token");


        String getCoursesResponse=
                given().log().all()
                .queryParam("access_token",authToken)
                .when()
                .get("oauthapi/getCourseDetails")
                .then().log().all()
                .extract().response().asString();

        jsonPath=new JsonPath(getCoursesResponse);
        String instructor=jsonPath.getString("instructor");

        Assert.assertEquals(instructor,"RahulShetty");
    }
}
