package jira.tests;

import com.github.javafaker.Faker;
import io.restassured.RestAssured;
import jira.api.AddAttachmentToIssue;
import jira.api.CreateIssue;
import jira.api.GetIssue;
import org.testng.annotations.BeforeSuite;
import utils.PropsReader;

public class TestBase {

    Faker faker;
    CreateIssue createIssue;
    GetIssue getIssue;
    AddAttachmentToIssue addAttachmentToIssue;

    @BeforeSuite
    public void beforeSuite() {

        try {
            faker=new Faker();
            createIssue=new CreateIssue();
            getIssue=new GetIssue();
            addAttachmentToIssue=new AddAttachmentToIssue();

            PropsReader.load("src\\test\\resources\\config\\config.properties");
            RestAssured.baseURI = PropsReader.getValue("BaseURI");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
