package ecommerce.tests;

import ecommerce.apis.*;
import ecommerce.pojos.*;
import ecommerce.specbuilders.RequestSpecBuilders;
import io.restassured.RestAssured;
import org.testng.Assert;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import utils.PropsReader;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class OrderTest {

    LoginResponsePojo login;

    @BeforeSuite
    public void beforeSuite() throws IOException {
        PropsReader.load("src\\test\\resources\\config\\config.properties");
        RestAssured.baseURI="https://rahulshettyacademy.com/api/ecom";
        login=LoginAPI.login();
        RequestSpecBuilders.login=login;
    }

    @Test
    public void verifyCreateOrder(){

        String productId = "68a961459320a140fe1ca57a";

        //Get Product details
        ProductPojo productPojo=GetProductAPI.get(productId);

        //Add To Cart
        AddToCartAPI.addProductsToCart(productPojo);


        Map<String,Object> map = new HashMap<>();
        map.put("country","India");
        map.put("productOrderedId",productId);

        //Create Order
        CreateOrderResponsePojo orderResponsePojo=CreateOrderAPI.create(map);

        List<String> orders=orderResponsePojo.getOrders();

        //Get Order
        GetOrderDetailsPojo getOrderDetailsPojo=GetOrderDetailsAPI.get(orders.get(0));
        GetOrderDataPojo data=getOrderDetailsPojo.getData();

        Assert.assertEquals(login.getUserId(),data.getOrderById(),"The OrderById is not matching.");
    }


}
