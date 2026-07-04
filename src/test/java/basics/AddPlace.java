package basics;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.Assert;

import files.Payload;
import files.ReUsableMethods;
import groovy.lang.Newify;

public class AddPlace {

	public static void main(String[] args) throws IOException {
		RestAssured.baseURI="https://rahulshettyacademy.com";
	String response=	given().log().all().header("Content-Type","application/json").queryParam("key", "qaclick123")
		.body(new String(Files.readAllBytes(Paths.get("C:\\Users\\silim\\OneDrive\\Documents\\Rohini\\AddPlace.json"))))
		.when().post("maps/api/place/add/json")
		.then().statusCode(200).body("scope", equalTo("APP")).header("Server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();;
		
		JsonPath jsonPath=ReUsableMethods.rawToSring(response);
		String placeID=jsonPath.getString("place_id");
		
	System.out.println(placeID);
	
	String newAddress="70 summer walk, USA";
	
	//PUT
String updateResponse= 	given().log().all().queryParam("place_id", placeID).queryParam("key", "qaclick123")
//1.body(Payload.updatePlace())
.body(" {\r\n"
		+ "\"place_id\":\""+placeID+"\",\r\n"
		+ "\"address\":\""+newAddress+"\",\r\n"
		+ "\"key\":\"qaclick123\"\r\n"
		+ "}")
	.when().put("maps/api/place/update/json")
	.then().assertThat().statusCode(200).extract().response().asString();

System.out.println(updateResponse);
JsonPath js1=ReUsableMethods.rawToSring(updateResponse);
String successMessage=js1.get("msg");
System.out.println(successMessage);


String getResponse=  given().log().all().queryParam("key","qaclick123").queryParam("place_id", placeID)
.when().get("maps/api/place/get/json")
.then().log().all().statusCode(200).body("address", equalTo(newAddress)).extract().response().asString();
System.out.println(getResponse);

JsonPath js2=ReUsableMethods.rawToSring(getResponse);
String actualAddress=js2.get("address");
System.out.println(actualAddress);
Assert.assertEquals(actualAddress, newAddress);
	
	}
	
	

}
