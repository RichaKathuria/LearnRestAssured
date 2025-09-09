package utils;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class PropsReader {

    private static Properties properties;

    public static void load(String file) throws IOException {
        FileReader reader=new FileReader(file);
        properties = new Properties();
        properties.load(reader);
    }

    public static String getValue(String key){
        return properties.getProperty(key,"");
    }

}
