package files;
import static io.restassured.RestAssured.given;

import org.testng.Assert;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
public class GraphQLScript {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Query
		
		String response=given().log().all().header("Content-Type","application/json")
		.body("{\"query\":\"query ($characterId: Int!, $episodeId: Int!) {\\n  character(characterId: $characterId) {\\n    name\\n    gender\\n    status\\n    id\\n  }\\n  location(locationId: 23966) {\\n    name\\n    dimension\\n  }\\n  episode(episodeId: $episodeId) {\\n    name\\n    air_date\\n    episode\\n  }\\n}\\n\",\"variables\":{\"characterId\":17225,\"episodeId\":16280}}")
		.when().post("https://rahulshettyacademy.com/gq/graphql")
		.then().log().all().extract().response().asString();
		
		System.out.println(response);
		JsonPath jp = new JsonPath(response);
		String characterName =jp.getString("data.character.name");
		System.out.println(characterName);
		Assert.assertEquals(characterName, "Arun");
		
		//Mutations
		String mutationResponse=given().log().all().header("Content-Type","application/json")
				.body("{\"query\":\"mutation($locationName:String!,$characterName:String!,$episodeName:String!)\\n{\\n  createLocation(location :{name:$locationName,type: \\\"SouthZone\\\" ,dimension:\\\"234\\\"})\\n  {\\n    id\\n  }\\n  createCharacter(character :{name: $characterName,type:\\\"Protoganist\\\",status:\\\"Alive\\\",species:\\\"not identified\\\",gender:\\\"Male\\\",image:\\\"png\\\",originId:23966,locationId:23966})\\n  {\\n    id\\n  }\\n  createEpisode(episode :{name : $episodeName, air_date : \\\"06/19/2016\\\",episode :\\\"Season:6 & episode:9\\\"})\\n  {\\n    id\\n  }\\n}\\n\",\"variables\":{\"locationName\":\"Nezealand\",\"characterName\":\"Jon Snow\",\"episodeName\":\"Battle of bastards\"}}")
				.when().post("https://rahulshettyacademy.com/gq/graphql")
				.then().log().all().extract().response().asString();
				
				System.out.println(mutationResponse);
				//JsonPath js = new JsonPath(mutationResponse);
				
	}

}
