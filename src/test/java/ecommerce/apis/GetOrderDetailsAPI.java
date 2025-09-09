package ecommerce.apis;

import ecommerce.consts.Endpoints;
import ecommerce.pojos.GetOrderDetailsPojo;

import static io.restassured.RestAssured.*;

import ecommerce.specbuilders.RequestSpecBuilders;
import io.restassured.RestAssured.*;

public class GetOrderDetailsAPI {

    public static GetOrderDetailsPojo get(String orderID){
        return given()
                .log().all()
                .spec((RequestSpecBuilders.withAuth()))
                .queryParam("id",orderID)
                .when()
                .get(Endpoints.getOrderDetail)
                .then().log().all()
                .assertThat().
                statusCode(200)
                .extract().response().as(GetOrderDetailsPojo.class);
    }
}
