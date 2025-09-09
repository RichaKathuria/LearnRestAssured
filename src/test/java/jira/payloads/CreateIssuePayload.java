package jira.payloads;

public class CreateIssuePayload {

    public static String getPayload(String summary, String value){

        return "{\n" +
                "    \"fields\": {\n" +
                "        \"project\": {\n" +
                "            \"key\": \"SCRUM\"\n" +
                "        },\n" +
                "        \"issuetype\": {\n" +
                "            \"name\": \"Bug\"\n" +
                "        },\n" +
                "        \"summary\": \"" + summary + "\",\n" +
                "        \"description\": [\n" +
                "            \"value\",\n" +
                "            \""+value+"\"\n" +
                "        ]\n" +
                "    }\n" +
                "}";
    }
}
