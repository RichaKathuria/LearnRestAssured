package jira.api;

import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import jira.payloads.CreateIssuePayload;
import utils.PropsReader;

import java.util.Map;

import static io.restassured.RestAssured.given;


public class GetIssue extends BaseClass{

    public String hitEndpoint(Map<String,Object> map){

        String id = String.valueOf(map.get("id"));
        return given()
                .log().all()
                .headers("Authorization", "Basic "+ PropsReader.getValue("Base64Token"))
                .contentType(ContentType.JSON)
                .when()
                .get(id)
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .extract().response().asString();
    }


    public static String getSummaryFromResponse(String response){
        JsonPath jsonPath=new JsonPath(response);
        return jsonPath.getString("fields.summary");
    }
}
