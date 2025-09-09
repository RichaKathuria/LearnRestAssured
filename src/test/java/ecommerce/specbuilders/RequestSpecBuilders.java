package ecommerce.specbuilders;

import ecommerce.pojos.LoginResponsePojo;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class RequestSpecBuilders {

    public static LoginResponsePojo login;


    public static RequestSpecification getCommonRequestSpec(){

        RequestSpecification requestSpecification=
                new RequestSpecBuilder()
                        .setBaseUri("https://rahulshettyacademy.com/api/ecom")
                        .setContentType(ContentType.JSON)
                        .build();


        return requestSpecification;
    }

    public static RequestSpecification withAuth(){
        RequestSpecification authReqSpec=
                new RequestSpecBuilder().addHeader("Authorization",login.getToken())
                        .addRequestSpecification(getCommonRequestSpec())
                        .build();

        return authReqSpec;
    }
}
