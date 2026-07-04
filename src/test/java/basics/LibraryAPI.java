package basics;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
//import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import files.LibraryPayload;
import files.ReUsableMethods;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import java.security.PublicKey;

import io.restassured.path.json.JsonPath;

public class LibraryAPI {
	@Test(dataProvider = "BookData")
	public static void addBook(String isbn,String aisle) {
		
//		JsonPath jsonPath=new JsonPath(LibraryPayload.addBook());
		RestAssured.baseURI="http://216.10.245.166";
	String response=	given().body(LibraryPayload.addBook(isbn,aisle))
		.when().header("Content-Type","application/json")
		.post("Library/Addbook.php")
		.then().log().all().extract().response().asString();
	JsonPath jsonPath=ReUsableMethods.rawToSring(response);
String successMsg=	jsonPath.get("Msg");
String bookID=	jsonPath.get("ID");
System.out.println(successMsg+" added BOOK ID: "+bookID);

Assert.assertEquals(successMsg, "successfully added");





//Get created book with ID
String getBook= given().queryParam("ID", bookID)
.when().get("Library/GetBook.php")
.then().log().all().statusCode(200).extract().response().asString();
System.out.println(getBook);
JsonPath js1=ReUsableMethods.rawToSring(getBook);
String isbn_result=js1.getString("isbn");
System.out.println(isbn_result);
String getAuthor=js1.getString("author");
System.out.println(getAuthor);
//
//
//
////Get created book with author
//String getBookAuthor= given().log().all().header("Content-Type","application/json").queryParam("AuthorName", "Rohi Foe")
//.when().get("Library/GetBook.php")
//.then().log().all().statusCode(200).extract().response().asString();
//JsonPath js2=ReUsableMethods.rawToSring(getBookAuthor);
//String isbn_withAuthor=js2.getString("isbn");
//String aisle_withAuthor=js2.getString("aisle");
//System.out.println("Result: "+isbn_withAuthor+" "+aisle_withAuthor);
//
//delete 

String deleteResponse= given().body(" {\r\n"
		+ "\"ID\" : \""+bookID+"\"\r\n"
		+ "} ").when().delete("/Library/DeleteBook.php")

.then().log().all().statusCode(200).extract().response().asString();
JsonPath js3=ReUsableMethods.rawToSring(deleteResponse);
System.out.println(deleteResponse);
String deletemsg=js3.getString("msg");
System.out.println(deletemsg);






	}
	
	@DataProvider(name="BookData")
	public Object[][] getData() {
		return new Object[][] { {"fgaw","4321"},{"mhkw","5675"},{"kljw","6678"}  };
		}
	
//	@DataProvider(name="IDData")
//	public Object[][] deleteData() {
//		return new Object[][] { {"fgap4321"},{"mhkp5675"},{"kljp6678"}  };
//		}
//	}
//	
	
	
}
