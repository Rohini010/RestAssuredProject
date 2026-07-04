package basics;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.temporal.IsoFields;

import files.ReUsableMethods;

public class JiraCloudAPI {

	public static void main(String[] args) throws IOException {
		
		
		RestAssured.baseURI="https://silimkarr.atlassian.net";
		//create bug
	       String jsonBody = new String(Files.readAllBytes(Paths.get("C:\\Users\\silim\\OneDrive\\Documents\\Rohini\\BugPayload.json")));
String successMsg=		given().header("Content-Type","application/json")
		.header("Authorization","Basic c2lsaW1rYXJyQGdtYWlsLmNvbTpBVEFUVDN4RmZHRjBDM3lsVm5zT3EtbWZBa1lncTRxZmdRTFVrYktybXBDdVlnMkRqZUkwUlNBRFg2YnFUZm1ySS1NZWxBZ0R4SE1WY3BqUElGZi1YUEZxRGtjb19OXzhzb2U4V0tnSHAyS0pqb0JXbEdNVl9mSWdfTE9sSmpadjI2czJYQlFqWko0SHFKRUZrUHZFNDRYYXl4MnExYjNUd0V0YmVMaFIteGYzOHhCMEdad1o2clE9MjFEREY2OTg=")
		.body(jsonBody).when().post("rest/api/3/issue")
		.then().log().all().assertThat().statusCode(201).extract().response().asString();


JsonPath js1=ReUsableMethods.rawToSring(successMsg);
String issueID=js1.getString("id");
System.out.println(issueID);


//add attachment to the bug

String attachmentResposne=given().pathParam("key", issueID).
header("X-Atlassian-Token","no-check").header("Authorization","Basic c2lsaW1rYXJyQGdtYWlsLmNvbTpBVEFUVDN4RmZHRjBDM3lsVm5zT3EtbWZBa1lncTRxZmdRTFVrYktybXBDdVlnMkRqZUkwUlNBRFg2YnFUZm1ySS1NZWxBZ0R4SE1WY3BqUElGZi1YUEZxRGtjb19OXzhzb2U4V0tnSHAyS0pqb0JXbEdNVl9mSWdfTE9sSmpadjI2czJYQlFqWko0SHFKRUZrUHZFNDRYYXl4MnExYjNUd0V0YmVMaFIteGYzOHhCMEdad1o2clE9MjFEREY2OTg=")
.multiPart("file",new File("C:\\Users\\silim\\OneDrive\\Pictures\\Screenshots\\Screenshot (74).png"))
.when().post("rest/api/3/issue/{key}/attachments")
.then().log().all().assertThat().statusCode(200).extract().response().asString();
System.out.println(attachmentResposne);
System.out.println("ADD COMMENT ISSUE");

//add comment

String commentBody= new String( Files.readAllBytes(Paths.get("C:\\Users\\silim\\OneDrive\\Documents\\Rohini\\CommentPayload.json")));
String commentResponse=given().pathParam("key", issueID)
.header("Content-Type","application/json")
.header("Authorization","Basic c2lsaW1rYXJyQGdtYWlsLmNvbTpBVEFUVDN4RmZHRjBDM3lsVm5zT3EtbWZBa1lncTRxZmdRTFVrYktybXBDdVlnMkRqZUkwUlNBRFg2YnFUZm1ySS1NZWxBZ0R4SE1WY3BqUElGZi1YUEZxRGtjb19OXzhzb2U4V0tnSHAyS0pqb0JXbEdNVl9mSWdfTE9sSmpadjI2czJYQlFqWko0SHFKRUZrUHZFNDRYYXl4MnExYjNUd0V0YmVMaFIteGYzOHhCMEdad1o2clE9MjFEREY2OTg=")
.body(commentBody).when().post("rest/api/3/issue/{key}/comment")
.then().log().all().assertThat().statusCode(201).extract().response().asString();
System.out.println(commentResponse);

System.out.println("GET ISSUE");

//Get Issue ID
String getResponse=  given().header("Accept","application/json").pathParam("key", issueID)
.header("Authorization","Basic c2lsaW1rYXJyQGdtYWlsLmNvbTpBVEFUVDN4RmZHRjBDM3lsVm5zT3EtbWZBa1lncTRxZmdRTFVrYktybXBDdVlnMkRqZUkwUlNBRFg2YnFUZm1ySS1NZWxBZ0R4SE1WY3BqUElGZi1YUEZxRGtjb19OXzhzb2U4V0tnSHAyS0pqb0JXbEdNVl9mSWdfTE9sSmpadjI2czJYQlFqWko0SHFKRUZrUHZFNDRYYXl4MnExYjNUd0V0YmVMaFIteGYzOHhCMEdad1o2clE9MjFEREY2OTg=")
.when().get("rest/api/3/issue/{key}").then().log().all().assertThat().statusCode(200).extract().response().asString();
JsonPath js3=ReUsableMethods.rawToSring(getResponse);
String accountID=js3.getString("fields.creator.accountId");
System.out.println("Account ID: "+accountID);

System.out.println("Put ISSUE");

//Assign issue
given().header("Accept","application/json")
.header("Content-Type","application/json")
.pathParam("key", issueID)
.header("Authorization","Basic c2lsaW1rYXJyQGdtYWlsLmNvbTpBVEFUVDN4RmZHRjBDM3lsVm5zT3EtbWZBa1lncTRxZmdRTFVrYktybXBDdVlnMkRqZUkwUlNBRFg2YnFUZm1ySS1NZWxBZ0R4SE1WY3BqUElGZi1YUEZxRGtjb19OXzhzb2U4V0tnSHAyS0pqb0JXbEdNVl9mSWdfTE9sSmpadjI2czJYQlFqWko0SHFKRUZrUHZFNDRYYXl4MnExYjNUd0V0YmVMaFIteGYzOHhCMEdad1o2clE9MjFEREY2OTg=")
.body("  {\r\n"
		+ "  \"accountId\": \""+accountID+"\"\r\n"
		+ "}   ")
.when().put("rest/api/3/issue/{key}/assignee").then().log().all().assertThat().statusCode(204);


System.out.println("Delete ISSUE");

//delete issue
given()
.pathParam("key", issueID)
.header("Authorization","Basic c2lsaW1rYXJyQGdtYWlsLmNvbTpBVEFUVDN4RmZHRjBDM3lsVm5zT3EtbWZBa1lncTRxZmdRTFVrYktybXBDdVlnMkRqZUkwUlNBRFg2YnFUZm1ySS1NZWxBZ0R4SE1WY3BqUElGZi1YUEZxRGtjb19OXzhzb2U4V0tnSHAyS0pqb0JXbEdNVl9mSWdfTE9sSmpadjI2czJYQlFqWko0SHFKRUZrUHZFNDRYYXl4MnExYjNUd0V0YmVMaFIteGYzOHhCMEdad1o2clE9MjFEREY2OTg=")	
.when().delete("rest/api/3/issue/{key}").then().log().all().assertThat().statusCode(204);



	}

	
}
