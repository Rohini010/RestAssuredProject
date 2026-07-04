package basics;

import org.testng.Assert;

import files.Payload;
import files.ReUsableMethods;
import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {
	public static void main(String[] args) {
		JsonPath jsonPath=new JsonPath(Payload.comlexJSONResp());
		
		int countCourse=   jsonPath.getInt("courses.size()");
		System.out.println(countCourse);
		
		int purchaseAmount=jsonPath.getInt("dashboard.purchaseAmount");
		
		System.out.println(purchaseAmount);
		
	String firstTitle=	jsonPath.get("courses[0].title");
	System.out.println(firstTitle);
	
	for(int i=0;i<countCourse;i++) {
		String courseName=jsonPath.getString("courses["+i+"].title");
		int coursePrice=jsonPath.getInt("courses["+i+"].price");
		System.out.println(courseName+" : "+coursePrice);
		
		
	}
	int sum=0;
	for(int i=0;i<countCourse;i++) {
		int coursePrice=jsonPath.getInt("courses["+i+"].price");
		int courseSold=jsonPath.getInt("courses["+i+"].copies");
		 sum=sum+(coursePrice*courseSold);	
		 
		 
	}
	
	System.out.println(sum);
	Assert.assertEquals(purchaseAmount, sum);
	
	
	for(int i=0;i<countCourse;i++) {
		String courseName=jsonPath.getString("courses["+i+"].title");	
		int courseSold=jsonPath.getInt("courses["+i+"].copies");
if(courseName.equalsIgnoreCase("RPA")) {
			System.out.println("Copies of RPA: "+courseSold);
			break;
		}

	}
	}

}
