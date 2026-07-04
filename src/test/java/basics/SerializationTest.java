package basics;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.GMAP;
import pojo.Location;
import pojo.SerializationResp;

import static io.restassured.RestAssured.*;

import java.lang.invoke.StringConcatFactory;
import java.net.ResponseCache;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;

public class SerializationTest {

	public static void main(String[] args) {
		GMAP mGmap=new GMAP();
		
		mGmap.setAccuracy(50);
		mGmap.setName("Frontline house");
		mGmap.setPhone_number("(+91) 983 893 3937");
		mGmap.setAddress("29, side layout, cohen 09");
		mGmap.setWebsite("http://google.com");
		mGmap.setLanguage("French-IN");
		List<String> l1=new ArrayList<String>();
		l1.add("shoe park");
		l1.add("shop");
		mGmap.setTypes(l1);
		Location location=new Location();
		location.setLat(-38.383494);
		location.setLng(33.427362);
		
		mGmap.setLocation(location);
		
		
	RequestSpecification requestSpecification=	new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com/").setContentType(ContentType.JSON).addQueryParam("key", "qaclick123").build();
		
		RestAssured.baseURI="https://rahulshettyacademy.com/";
	RequestSpecification reqSpec=	given().log().all().spec(requestSpecification).body(mGmap);
ResponseSpecification responseSpecification	 =new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
	
	

SerializationResp resp=	reqSpec.post("maps/api/place/add/json").then().log().all().spec(responseSpecification).extract().response().as(SerializationResp.class);
String actualPlace=resp.getPlace_id();
System.out.println(actualPlace);
String actualstatus=resp.getStatus();
Assert.assertEquals(actualstatus,"OK");
	}

}
