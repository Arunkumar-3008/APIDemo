package files;

import static io.restassured.RestAssured.given;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class DynamicJson {
	
	@Test(dataProvider="Books")
	public void AddBook(String isbn ,String aisle)
	{
		RestAssured.baseURI="http://216.10.245.166";
		String response =given().log().all().header("Content-Type","application/json").body(payload.addbook(isbn,aisle))
		.when().post("Library/Addbook.php")
		.then().log().all().assertThat().statusCode(200)
		.extract().response().asString();
		JsonPath js = ResusableMetheods.rawtoJSON(response);
		String ID =js.get("ID");
		System.out.println(ID);
		System.out.println("Changes reflected ");
		
		//to reuse the same attributes do delete  once created
		
		}
	@DataProvider(name ="Books")
	public Object[][] getData()
	{
		//array = collection of elements 
		//multidimensional array = collection of arrays denoted by [][]
		
		return new Object[][] {{"shru","0702"},{"thi","2000"},{"Arun","3008"}};
	}

}
