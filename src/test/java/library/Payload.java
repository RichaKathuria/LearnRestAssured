package library;

import java.util.Map;

public class Payload {

    public static String addBookPayload(Map<String,String> map){

        String name = map.get("name");
        String isbn = map.get("isbn");
        String aisle = map.get("aisle");
        String author = map.get("author");

        return "{\n" +
                "\n" +
                "\"name\":\""+name+"\",\n" +
                "\"isbn\":\""+isbn+"\",\n" +
                "\"aisle\":\""+aisle+"\",\n" +
                "\"author\":\""+author+"\"\n" +
                "}\n";
    }
}
