package jira.tests;

import io.restassured.path.json.JsonPath;
import jira.api.CreateIssue;
import jira.api.GetIssue;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class TestIssueEndpoints extends TestBase{


    @BeforeMethod
    public void beforeMethod(){

    }

    @Test
    public void verifyCreateIssue(){

        String summary = faker.shakespeare().asYouLikeItQuote();
        String description = faker.lorem().fixedString(10);

        Map<String, Object> map = new HashMap<>();
        map.put("summary",summary);
        map.put("value",description);

        String createResponse = createIssue.hitEndpoint(map);
        JsonPath jsonPath=new JsonPath(createResponse);
        String id = jsonPath.getString("id");

        map.clear();
        map.put("id",id);
        String getResponse = getIssue.hitEndpoint(map);
        String actualSummary = GetIssue.getSummaryFromResponse(getResponse);

        Assert.assertEquals(actualSummary,summary,"The summary of create issue is not matching.");
    }

    @Test
    public void verifyAddAttachment(){

        String summary = faker.shakespeare().asYouLikeItQuote();
        String description = faker.lorem().fixedString(10);

        Map<String, Object> map = new HashMap<>();
        map.put("summary",summary);
        map.put("value",description);

        String createResponse = createIssue.hitEndpoint(map);
        JsonPath jsonPath=new JsonPath(createResponse);
        String id = jsonPath.getString("id");

        map.clear();
        map.put("id",id);
        map.put("file" , "src\\test\\resources\\attachmentFiles\\test.txt");

        addAttachmentToIssue.hitEndpoint(map);
    }
}
