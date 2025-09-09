package library;

import com.github.javafaker.Faker;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.*;

public class LibraryTests {

    @DataProvider(name = "BooksData")
    public Object[][] booksData() {

        Faker faker = new Faker();

        Object[][] obj = new Object[5][];

        for(int i =0 ; i<5 ; i++){
            String name = faker.book().title();
            String isbn = faker.lorem().word();
            String aisle = faker.number().digits(5);
            String author = faker.name().fullName();

            Map<String, String> map = new HashMap<>();
            map.put("name", name);
            map.put("isbn", isbn);
            map.put("aisle", aisle);
            map.put("author", author);

            Object[] inner = new Object[1];
            inner[0]=map;
            obj[i] = inner;
        }


        return obj;
    }

    @Test(dataProvider = "BooksData")
    public void createBookTest(Map<String, String> map) {
        RestAssured.baseURI = "http://216.10.245.166";

        String addBookResponse =
                given().log().all()
                        .headers("Content-Type", ContentType.JSON)
                        .body(Payload.addBookPayload(map))
                        .when()
                        .post("/Library/Addbook.php")
                        .then()
                        .log().all()
                        .assertThat().statusCode(200).extract().response().asString();

        JsonPath jsonPathAddBook = new JsonPath(addBookResponse);
        String ID = jsonPathAddBook.getString("ID");


        String author = map.get("author");
        String name = map.get("name");

        String getBookResponse =
                given().log().all()
                        .queryParam("AuthorName", author)
                        .when()
                        .get("/Library/GetBook.php")
                        .then().log().all()
                        .assertThat().statusCode(200)
                        .extract().response().asString();

        JsonPath getBookPath = new JsonPath(getBookResponse);

        List<Map<String, String>> list = getBookPath.getList("$");
        System.out.println("The size of array is " + list.size());

        for (Map<String, String> map1 : list) {
            String bookName = map1.get("book_name");
            Assert.assertEquals(bookName, name);
        }

    }

    @AfterMethod
    public void afterMethod(){
        System.out.println("***********************************************************");
    }
}



