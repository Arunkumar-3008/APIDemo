import org.testng.Assert;
import org.testng.annotations.Test;

import files.payload;
import io.restassured.path.json.JsonPath;

public class SumValidation {

	@Test
	public void sumOfCourses() {
		
		//Verify the total purchase amount with all prices 
		
		JsonPath js = new JsonPath(payload.CoursePrize());
		
		int purchaseAmount = js.getInt("dashboard.purchaseAmount");
		System.out.println(purchaseAmount);
		
		int coursescount = js.getInt("courses.size()");
		System.out.println(coursescount);
		int sum = 0;
		
		for(int i = 0;i<coursescount;i++) {
			
			int price =js.getInt("courses["+i+"].price");
			int copies =js.getInt("courses["+i+"].copies");
			
			int amount = price * copies;
			System.out.println(amount);
			sum =sum + amount ;

			
		}
		System.out.println(sum);
		
		
		  
		Assert.assertEquals(sum,purchaseAmount);

	}

}
