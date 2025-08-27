import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.Assert;

import files.ResusableMetheods;
import files.payload;


public class Bascis {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		// Add Place API-Automation
		
		//given - all input details we give, (Base URL,params,header,body)
		//when - submit the details (API), (Resource,http metheod)
		//then - validate the response
		//convert of the file to string->content of the file into byte ->byte data into string 
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String response = given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body(new String (Files.readAllBytes(Paths.get("C:\\Users\\Udhayarekha.s\\Downloads\\Location.json.json")))).when().post("/maps/api/place/add/json")
		.then().assertThat().statusCode(200)
		.body("scope",equalTo("APP"))
		.header("Server","Apache/2.4.52 (Ubuntu)").extract().response().asString();
		//Add place -> Update place with new address -> Get place to validate if New address is present in response
		System.out.println(response);
		JsonPath js = new JsonPath(response);//for parsing Json
		String place_id = js.getString("place_id");
		System.out.println(place_id);
		//Update Place
		
		String newAddress = "70 summer walk, USA";
		
		given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json").body("{\r\n"
				+ "\"place_id\":\""+place_id+"\",\r\n"
				+ "\"address\":\""+newAddress+"\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}")
		.when().put("/maps/api/place/update/json")
		.then().log().all().assertThat().statusCode(200).body("msg",equalTo("Address successfully updated"));
		
		//get place 
		
		String getPlaceResponse = given().log().all().queryParam("key", "qaclick123").queryParam("place_id",place_id)
		.when().get("/maps/api/place/get/json")
		//.then().log().all().assertThat().statusCode(200).body("address",equalTo(newAddress));
		.then().assertThat().statusCode(200).extract().response().asString();
		JsonPath jp = ResusableMetheods.rawtoJSON(getPlaceResponse);
		String address= jp.getString("address");
		System.out.println(address);
		Assert.assertEquals(newAddress,address);
		
		
	
	
	
	
	}

}
