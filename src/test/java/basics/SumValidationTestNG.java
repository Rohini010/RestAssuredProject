package basics;

import org.testng.Assert;
import org.testng.annotations.Test;

import files.Payload;
import groovy.transform.Final;
import io.restassured.path.json.JsonPath;

public class SumValidationTestNG {

	
	@Test
	public static void courseSum() {
		JsonPath jsonPath = new JsonPath(Payload.comlexJSONResp());

		int countCourse = jsonPath.getInt("courses.size()");
		int sum=0;
		int purchaseAmount=jsonPath.getInt("dashboard.purchaseAmount");
		for (int i = 0; i < countCourse; i++) {
			String courseName = jsonPath.getString("courses[" + i + "].title");
			int courseSold = jsonPath.getInt("courses[" + i + "].copies");
			int coursePrice =jsonPath.getInt("courses[" + i + "].price");
			int amount=courseSold*coursePrice;
			
			System.out.println(courseName+" : "+amount);
			sum=sum+amount;

		}
		System.out.println("Final total: "+sum);
		Assert.assertEquals(purchaseAmount,sum);
	}
}
