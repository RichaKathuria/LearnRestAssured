package ecommerce.apis;

import ecommerce.consts.Endpoints;
import ecommerce.pojos.*;

import java.util.*;

import static io.restassured.RestAssured.*;

import ecommerce.specbuilders.RequestSpecBuilders;
import io.restassured.RestAssured.*;


public class CreateOrderAPI {

    public static CreateOrderResponsePojo create(Map<String, Object> map){

        OrderRequestPojo orderRequestPojo = new OrderRequestPojo();
        orderRequestPojo.setProductOrderedId(String.valueOf(map.get("productOrderedId")));
        orderRequestPojo.setCountry(String.valueOf(map.get("country")));

        CreateOrderPojo createOrderPojo = new CreateOrderPojo();
        createOrderPojo.setOrders(Arrays.asList(new OrderRequestPojo[]{orderRequestPojo}));

        return given()
                .log().all()
                .spec((RequestSpecBuilders.withAuth()))
                .body(createOrderPojo)
                .when().post(Endpoints.createOrder)
                .then()
                .assertThat().statusCode(201)
                .extract().response().as(CreateOrderResponsePojo.class);

    }

}
