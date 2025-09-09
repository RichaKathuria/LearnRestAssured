package maps.payloads;

import java.util.Map;

public class GoogleAPIPayload {




    public static String createPlace(Map<String,String> map){
        String name=map.get("name");
        String phoneNum=map.get("phoneNum");
        String address=map.get("address");

        return "{\n" +
                "  \"location\": {\n" +
                "    \"lat\": -38.383494,\n" +
                "    \"lng\": 33.427362\n" +
                "  },\n" +
                "  \"accuracy\": 50,\n" +
                "  \"name\": \""+name+"\",\n" +
                "  \"phone_number\": \""+phoneNum+"\",\n" +
                "  \"address\": \""+address+"\",\n" +
                "  \"types\": [\n" +
                "    \"shoe park\",\n" +
                "    \"shop\"\n" +
                "  ],\n" +
                "  \"website\": \"http://google.com\",\n" +
                "  \"language\": \"French-IN\"\n" +
                "}\n";
    }
}
