package oauthpractice;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import oauthpractice.pojos.AllCoursesInfo;
import oauthpractice.pojos.WebAutomation;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.given;


public class TestPojo {

    @Test
    public void getCoursesTest(){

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


        AllCoursesInfo getCoursesResponse=
                given().log().all()
                .queryParam("access_token",authToken)
                .when()
                .get("oauthapi/getCourseDetails")
                .then().log().all()
                .extract().response().as(AllCoursesInfo.class);

        String instructor=getCoursesResponse.getInstructor();

        Assert.assertEquals(instructor,"RahulShetty");

        List<WebAutomation> webAutomations= getCoursesResponse.getCourses().getWebAutomation();
        double totalPrice=0;
        for(WebAutomation course:webAutomations){
            totalPrice+=Double.parseDouble(course.getPrice());
        }

        System.out.println("The total price is "+totalPrice);
    }
}
