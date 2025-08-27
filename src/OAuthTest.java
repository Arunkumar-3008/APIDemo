import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;

import Pojo.Api;
import Pojo.WebAutomation;
import Pojo.getCourse;

public class OAuthTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String[] courseTitles = {"Selenium Webdriver Java","Cypress","Protractor"};		
		RestAssured.baseURI="https://rahulshettyacademy.com/";
		
		String responseToken=given().log().all().formParams("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParams("client_secret","erZOWM9g3UtwNRj340YYaK_W").formParams("grant_type","client_credentials")
		.formParams("scope","trust")
		.when().post("oauthapi/oauth2/resourceOwner/token")
		.then().log().all().assertThat().statusCode(200)
		.extract().response().asString();
		
		JsonPath jp = new JsonPath(responseToken);
		
		String access_Token = jp.getString("access_token");
		System.out.println(access_Token);
		
		 getCourse gc = given().log().all().queryParam("access_token",access_Token)
		.when().get("oauthapi/getCourseDetails")
		.then().log().all().assertThat().statusCode(401).extract().as(getCourse.class);
		System.out.println(gc.getExpertise());
		System.out.println(gc.getInstructor()) ;
		System.out.println(gc.getLinkedIn()) ;
		System.out.println(gc.getServices()) ;
		System.out.println(gc.getUrl()) ;
		System.out.println(gc.getCourses().getWebAutomation().get(1).getCourseTitle()) ;
		
		ArrayList<String> a = new ArrayList<String>();
		
		List<WebAutomation> WebAutomationCourses = gc.getCourses().getWebAutomation();
		
		for(int i = 0;i<WebAutomationCourses.size(); i++ )
		{
			if(WebAutomationCourses.get(i).getCourseTitle().equalsIgnoreCase("Cypress")) {
				System.out.println(WebAutomationCourses.get(i).getPrice());
				
			}
		}
		
		for(int i =0 ; i< WebAutomationCourses.size();i++) {
		//System.out.println(WebAutomationCourses.get(i).getCourseTitle());
			a.add(WebAutomationCourses.get(i).getCourseTitle());
		System.out.println(WebAutomationCourses.get(i).getPrice());
		}
		List<String> b = Arrays.asList(courseTitles);
		
		Assert.assertTrue(a.equals(b));
		
		
		
		int WebAutomationtotal = 0;
		
		for(int i = 0 ; i< WebAutomationCourses.size();i++) {
			int  prize = WebAutomationCourses.get(i).getPrice() ;
			WebAutomationtotal  = WebAutomationtotal + prize ;
			
		}
		System.out.println(WebAutomationtotal);
		
		List<Api> ApiCourses = gc.getCourses().getApi();
		for(int i = 0; i<ApiCourses.size();i++ )
		{
			System.out.println(ApiCourses.get(i).getCourseTitle());
			System.out.println(ApiCourses.get(i).getPrice());
		}
		
		
		
		

	}

}
