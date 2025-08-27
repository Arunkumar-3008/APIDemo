package files;
import static io.restassured.RestAssured.given;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.restassured.path.json.JsonPath;

public class oAuthTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//WebDriver driver = new ChromeDriver();
		
		//driver.get("https://accounts.google.com/v3/signin/identifier?opparams=%253Fauth_url%253Dhttps%25253A%25252F%25252Faccounts.google.com%25252Fo%25252Foauth2%25252Fv2%25252Fauth&dsh=S-484847256%3A1756210793596236&client_id=692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com&o2v=2&redirect_uri=https%3A%2F%2Frahulshettyacademy.com%2FgetCourse.php&response_type=code&scope=https%3A%2F%2Fwww.googleapis.com%2Fauth%2Fuserinfo.email&service=lso&flowName=GeneralOAuthFlow&continue=https%3A%2F%2Faccounts.google.com%2Fsignin%2Foauth%2Fconsent%3Fauthuser%3Dunknown%26part%3DAJi8hANjEUh3RkwL7is3GNerXZofzuzU9Yc4LLhYFWMG2h9AjFflNkDjZL5QATSW7uG3U9QtrnKU0p7GRgu9h4TGAx2cyoTWZOWfUSYtJS4ev3NQNgfX7IxRPDtqnWhh6-8n4Bzx3BnNz9pHhGmN5Zs_hk86vmDCabkpAE7-BnIGNy7bU-j7Hd5xn8sQl2zTWbKVVN7B97_NYAlgE93jUtC99vE3VbQT9QwmJaxZZabyoxbMio4bv-pp1dVHHkyWqJZXROgv4cB3Cq6YmCfe0FTxMMf5ueAYp0nWt8qtMtjnBdt1Uiy6Qn3_CLS_FBfACnTdocHRZBaLWmTYES_jH1l6tMtnest6UnDvf0AsoUm2h3K9wguvM7LVphQyPs4ZZzCNcNDR9gGT7nZX29OX2dZF9v173srbiNlMzWxfKL1eO-IW5PBaJVmxBl9c4PMbTK3lRYbBhQDjNTYyDKPqMHsgXjgsMgiDSQ%26flowName%3DGeneralOAuthFlow%26as%3DS-484847256%253A1756210793596236%26client_id%3D692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com%23&app_domain=https%3A%2F%2Frahulshettyacademy.com&rart=ANgoxcf4EBlKp_SmwLRbHmSQ74aOfnPLT7BPlg2t_7LgoJ_FKdqvCxu1IfkTAiE6ivgaZ5V1nTJo9KNRsL4-QVEYD0XMEc3fP7dm28rBdr0Lnx8pVZ2txfo");
		//driver.findElement(By.xpath("//input[@type='email']")).sendKeys("aruntendulkar3008@gmail.com");
		//driver.findElement(By.xpath("//input[@type='email']")).sendKeys(Keys.ENTER);
		//Thread.sleep(5000);
		//driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Arun1998");
		//driver.findElement(By.xpath("//input[@type='email']")).sendKeys(Keys.ENTER);
		//Thread.sleep(5000);
		//String url =driver.getCurrentUrl();
		String url = "https://rahulshettyacademy.com/getCourse.php?code=4%2F0AVMBsJiSsV8f9XdRXauHEgBaaEemoRUhCf30_arJMTrxdhVz1KHRNVkibYIQvTlePPQE0A&scope=email+https%3A%2F%2Fwww.googleapis.com%2Fauth%2Fuserinfo.email+openid&authuser=0&prompt=none";
		String partialcode=url.split("code=")[1];
		String code = partialcode.split("&scope")[0];
		System.out.println(code);
		
		String accessTokenResponse= 
				given()
				.urlEncodingEnabled(false)
				.queryParams("code",code)
				.queryParams("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
				.queryParams("client_secret","erZOWM9g3UtwNRj340YYaK_W")
				.queryParams("grant_type","authorization_code")
				.queryParams("state","verifyfjdss")
				.queryParams("session_state","ff4a89d1f7011eb34eef8cf02ce4353316d9744b..7eb8")
				.queryParam("scope","email+openid+https%3A%2F%2Fwww.googleapis.com%2Fauth%2Fuserinfo.email")
				.queryParams("redirect_uri","https://rahulshettyacademy.com/getCourse.php")
				.when().log().all()
				.post("https://www.googleapis.com/oauth2/v4/token").asString();
				System.out.println(accessTokenResponse);
				JsonPath jsonPath = new JsonPath(accessTokenResponse);
				String accessToken =
				jsonPath.getString("access_token");
				System.out.println(accessToken);

		
		String response = given().log().all().queryParam("access_token",accessToken )
						  .when().get("https://rahulshettyacademy.com/getCourse.php").asString();
		
		System.out.println(response);

	}

}
