import files.payload;
import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		JsonPath js = new JsonPath(payload.CoursePrize());
		
		//Print No of courses returned by API
		
		int coursescount = js.getInt("courses.size()");
		System.out.println(coursescount);
		
		//Print the purchase amount
		
		int amount = js.getInt("dashboard.purchaseAmount");
		System.out.println(amount);
		
		//Print Title of the 1st course
		
		String FirstCourse = js.getString("courses[0].title");
		System.out.println(FirstCourse);
		
		String SecondCourse = js.getString("courses[2].title");
		System.out.println(SecondCourse);
		
		
		//print all course title and their respective prices 
		
		for(int i = 0 ; i<coursescount ;i++) {
			String Courses = js.get("courses["+i+"].title");
			int  purchaseamount = js.getInt("courses["+i+"].price");
			
			System.out.println(Courses );
			System.out.println(purchaseamount );
		}
		//No.of copies sold by RPA
		
		for(int i = 0 ; i<coursescount ;i++) {
			String Courses = js.get("courses["+i+"].title");
			if(Courses.equalsIgnoreCase("RPA")) {
				
				int copies=js.getInt("courses["+i+"].copies");
				System.out.println(copies);
				break;
			}
			
		}
		
	}

}
