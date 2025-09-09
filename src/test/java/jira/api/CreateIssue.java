package jira.api;

import java.util.Map;

import static io.restassured.RestAssured.*;
import io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import jira.payloads.CreateIssuePayload;
import utils.PropsReader;



public class CreateIssue extends BaseClass {

    public String hitEndpoint(Map<String,Object> map){

        String summary = String.valueOf(map.get("summary"));
        String value = String.valueOf(map.get("value"));
        return given()
                .log().all()
                .headers("Authorization", "Basic "+ PropsReader.getValue("Base64Token"))
                .contentType(ContentType.JSON)
                .body(CreateIssuePayload.getPayload(summary,value))
                .when()
                .post()
                .then()
                .log().all()
                .assertThat()
                .statusCode(201)
                .extract().response().asString();
    }
}
