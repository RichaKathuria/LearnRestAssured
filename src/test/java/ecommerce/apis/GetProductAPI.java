package ecommerce.apis;

import ecommerce.consts.Endpoints;
import ecommerce.pojos.GetProductPojo;
import ecommerce.pojos.ProductPojo;

import static io.restassured.RestAssured.*;

import ecommerce.specbuilders.RequestSpecBuilders;
import io.restassured.RestAssured.*;
import io.restassured.builder.RequestSpecBuilder;


public class GetProductAPI {
    public static ProductPojo get(String id){

        GetProductPojo getProductPojo=
                given().log().all()
                        .spec((RequestSpecBuilders.withAuth()))
                                .when().get(Endpoints.getProductDetail+id)
                                .then().log().all()
                                .assertThat().statusCode(200).
                                extract().
                                response().
                                as(GetProductPojo.class);
        return getProductPojo.getData();
    }

}
