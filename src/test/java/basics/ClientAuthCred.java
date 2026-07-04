package basics;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import pojo.Api;
import pojo.GetCourse;
import pojo.WebAutomation;

import static io.restassured.RestAssured.*;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;

import files.ReUsableMethods;

public class ClientAuthCred {

	public static void main(String[] args) {
	
		
		RestAssured.baseURI="https://rahulshettyacademy.com/";
String authResponse	=	given().formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W").
		formParam("grant_type", "client_credentials")
		.formParam("scope", "trust")
		.when().post("oauthapi/oauth2/resourceOwner/token")
		.then().log().all().assertThat().statusCode(200).extract().response().asString();
		JsonPath js1=ReUsableMethods.rawToSring(authResponse);
		String access_token=js1.getString("access_token");
		System.out.println(access_token);
		
		
		
		//getCourse details
		System.out.println("USing json path");
	String getCouse=	 given().queryParam("access_token", access_token).when().get("oauthapi/getCourseDetails").then().log().all().extract().response().asString();
	JsonPath js2=ReUsableMethods.rawToSring(getCouse);
	String course_titleString=js2.getString("courses.webAutomation.courseTitle[0]");
	System.out.println(course_titleString);
	
	//USing deserialization
	GetCourse getCourseResp=	 given().queryParam("access_token", access_token).when().get("oauthapi/getCourseDetails").as(GetCourse.class);
	System.out.println(getCourseResp.getLinkedIn());
	System.out.println(getCourseResp.getExpertise());
	System.out.println(getCourseResp.getInstructor());
	System.out.println(getCourseResp.getUrl());
	
	//get 2nd course price from API 
	
	System.out.println(getCourseResp.getCourses().getApi().get(1).getCourseTitle());
	List<Api> apiDetails=   getCourseResp.getCourses().getApi();
	for(int i=0;i<apiDetails.size();i++) {
		String courseName=apiDetails.get(i).getCourseTitle();
		if (courseName.equalsIgnoreCase("SoapUI Webservices testing")) {
			
			System.out.println("Price: "+apiDetails.get(i).getPrice());
			
		}
	}
	
	String[] expectedcourseName={"Selenium Webdriver Java","Cypress","Protractor"};
	ArrayList<String> actualCourse=new ArrayList<String>();
	//iterate Webautomation course and assert coursetitle 
	List<WebAutomation> webetails=getCourseResp.getCourses().getWebAutomation();
	for(int i=0;i<webetails.size();i++) {
		
		actualCourse.add(webetails.get(i).getCourseTitle());
	}
	
	System.out.println(actualCourse);
List<String> expectedList=	Arrays.asList(expectedcourseName);
	Assert.assertTrue(actualCourse.equals(expectedList));
	
	}

}