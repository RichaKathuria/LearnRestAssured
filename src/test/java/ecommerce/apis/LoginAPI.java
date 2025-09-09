package ecommerce.apis;

import ecommerce.pojos.LoginResponsePojo;
import ecommerce.pojos.LoginRequestPojo;
import ecommerce.specbuilders.RequestSpecBuilders;

import static io.restassured.RestAssured.*;

import utils.PropsReader;

public class LoginAPI {


    public static LoginResponsePojo login(){

        String userName = PropsReader.getValue("userEmail");
        String userPassword = PropsReader.getValue("userPassword");

        LoginRequestPojo loginRequest=new LoginRequestPojo(userName,userPassword);

        LoginResponsePojo login =
                given()
                        .log().all()
                        .spec(RequestSpecBuilders.getCommonRequestSpec())
                        .body(loginRequest)
                        .when()
                        .post("auth/login")
                        .then()
                        .log().all()
                        .assertThat().statusCode(200).extract().response().as(LoginResponsePojo.class);
        return login;
    }
}
