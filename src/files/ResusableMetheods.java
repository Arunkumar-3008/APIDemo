package files;

import io.restassured.path.json.JsonPath;

public class ResusableMetheods {
	
	public static JsonPath rawtoJSON(String getResponse) {
		JsonPath jp = new JsonPath(getResponse);
		return jp;
	}

}
