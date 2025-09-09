package ecommerce.apis;

import ecommerce.consts.Endpoints;
import ecommerce.pojos.AddToCartRequestPojo;
import ecommerce.pojos.ProductPojo;
import ecommerce.specbuilders.RequestSpecBuilders;

import static io.restassured.RestAssured.given;

public class AddToCartAPI {


    public static void addProductsToCart(ProductPojo productPojo){

        AddToCartRequestPojo addToCartRequestPojo=new AddToCartRequestPojo();
        addToCartRequestPojo.setProduct(productPojo);
        addToCartRequestPojo.set_id(RequestSpecBuilders.login.getUserId());

        given()
                .log().all()
                .spec(RequestSpecBuilders.withAuth())
                .body(addToCartRequestPojo)
                .when().post(Endpoints.addToCart)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200);

    }
}
