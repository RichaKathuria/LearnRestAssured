package jira.api;

import io.restassured.http.ContentType;
import jira.payloads.CreateIssuePayload;
import utils.PropsReader;

import java.io.File;
import java.util.Map;

import static io.restassured.RestAssured.given;


public class AddAttachmentToIssue extends BaseClass{

    public String hitEndpoint(Map<String,Object> map){

        String id = String.valueOf(map.get("id"));
        String file = String.valueOf(map.get("file"));
        return given()
                .log().all()
                .headers("Authorization", "Basic "+ PropsReader.getValue("Base64Token"))
                .headers("X-Atlassian-Token","no-check")
                .contentType(ContentType.MULTIPART)
                .multiPart("file",new File(file))
                .when()
                .post(id+"/attachments")
                .then()
                .log().all()
                .assertThat()
                .statusCode(200)
                .extract().response().asString();
    }
}
