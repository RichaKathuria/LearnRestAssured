package others;

import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import java.io.*;

public class JSONLearn {
    public static void main(String[] args) throws IOException {
        FileReader reader=new FileReader(new File("src\\test\\java\\app\\example.json"));
        BufferedReader br = new BufferedReader(reader);
        StringBuilder sb=new StringBuilder();
        String line;
        while((line=br.readLine())!=null){
            sb.append(line);
        }

        System.out.println(sb);

        JsonPath path=new JsonPath(sb.toString());

        //1. Print No of courses returned by API
        int numOfCourses = path.getList("courses").size();
        System.out.println("The no. of courses returned by API are "+numOfCourses);

        //2.Print Purchase Amount
        int expectedPurchaseAmt =path.getInt("dashboard.purchaseAmount");
        System.out.println("The purchase amount is "+expectedPurchaseAmt);

        //3. Print Title of the first course
        String titleOfFirstCourse = path.getString("courses[0].title");
        System.out.println("The title of first course is "+titleOfFirstCourse);

        int actualPurchaseAmount=0;

        //4. Print All course titles and their respective Prices
        for(int i=0; i<numOfCourses; i++){
            int price = path.getInt("courses["+i+"].price");

            String title = path.getString("courses["+i+"].title");
            System.out.println("The price of course "+i+" is "+price+ " and it's title is "+title);

            int copies = path.getInt("courses["+i+"].copies");
            if(title.contentEquals("RPA")){
                System.out.println("The copies sold by RPA course is "+copies);
            }

            actualPurchaseAmount+=(price*copies);
        }

        //6. Verify if Sum of all Course prices matches with Purchase Amount

        Assert.assertEquals(actualPurchaseAmount, expectedPurchaseAmt);

    }


}
