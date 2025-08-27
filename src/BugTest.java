import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.File;


public class BugTest {
	
	@Test
	public void AddBug()
	{
		RestAssured.baseURI="https://aruntendulkar3008.atlassian.net/";
		String Issueresponse = given().log().all().header("Content-Type","application/json")
			.header("Authorization","Basic YXJ1bnRlbmR1bGthcjMwMDhAZ21haWwuY29tOkFUQVRUM3hGZkdGMFR1dnJfeHpaUmE4WWdhVE1sZEQ3NHhEcldHUEsxdEVNRXl3aGk1cXZVbzhnTGlnZFVodkcwRDB4UkQ2c1czVkU0TDVaX09WckVaYlpiQjhhVGdpOEhkSTA5X2Nsd2t1aUFSNEdpdGpmN1htMTFFVDhidGRyM0JtWVlVQmFJaER6MnZxcFN2M3haUmZjSG9vcGx5a3J5WDJ6WFo1a0liNlFIU05feHh0ektpWT0zRDNBN0U1Nw==")
			.body("{\r\n"
					+ "    \"fields\": {\r\n"
					+ "       \"project\":\r\n"
					+ "       {\r\n"
					+ "          \"key\": \"SCRUM\"\r\n"
					+ "       },\r\n"
					+ "       \"summary\": \"Automate bug-3\",\r\n"
					+ "       \"description\": \"Creating of an issue using project keys and issue type names using the REST API\",\r\n"
					+ "       \"issuetype\": {\r\n"
					+ "          \"name\": \"Bug\"\r\n"
					+ "       }\r\n"
					+ "   }\r\n"
					+ "}")
			.when().post("rest/api/2/issue").then().log().all().assertThat().statusCode(201)
			.extract().response().asString();
			JsonPath jp = new JsonPath(Issueresponse);
			
			String IssueId = jp.getString("id");
			System.out.println(IssueId);
			
			given().log().all().pathParam("key", IssueId)
			.header("X-Atlassian-Token","no-check")
			.header("Authorization","Basic YXJ1bnRlbmR1bGthcjMwMDhAZ21haWwuY29tOkFUQVRUM3hGZkdGMFR1dnJfeHpaUmE4WWdhVE1sZEQ3NHhEcldHUEsxdEVNRXl3aGk1cXZVbzhnTGlnZFVodkcwRDB4UkQ2c1czVkU0TDVaX09WckVaYlpiQjhhVGdpOEhkSTA5X2Nsd2t1aUFSNEdpdGpmN1htMTFFVDhidGRyM0JtWVlVQmFJaER6MnZxcFN2M3haUmZjSG9vcGx5a3J5WDJ6WFo1a0liNlFIU05feHh0ektpWT0zRDNBN0U1Nw==")
			.multiPart("file",new File("C:\\Users\\Udhayarekha.s\\Pictures\\Screenshots\\Screenshot (1).png"))
			.when().post("rest/api/2/issue/{key}/attachments")
			.then().log().all().assertThat().statusCode(200);
			
	}
	
	
	


}
