package basics;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.LoginRequest;
import pojo.LoginResponse;
import pojo.Order;
import pojo.OrderDetails;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;

import files.ReUsableMethods;

public class Ecommerce {
	public static void main(String[] args) {

		LoginRequest logreq = new LoginRequest();
		logreq.setUserEmail("test15215@gmail.com");
		logreq.setUserPassword("Password123");

		// login

		RequestSpecification requestSpecification = new RequestSpecBuilder()
				.setBaseUri("https://rahulshettyacademy.com/").setContentType(ContentType.JSON).build();

		ResponseSpecification responseSpecification = new ResponseSpecBuilder().expectContentType(ContentType.JSON)
				.expectStatusCode(200).build();

		RequestSpecification login_payload = given().spec(requestSpecification).body(logreq);

		LoginResponse resp = login_payload.when().post("api/ecom/auth/login").then().spec(responseSpecification)
				.extract().response().as(LoginResponse.class);

		String auth = resp.getToken();
		String id = resp.getUserId();
		System.out.println("Auth: " + auth);
		System.out.println("User ID: " + id);

		
		
		// Add PRoduct
		RequestSpecification addprodRequestSpecification = new RequestSpecBuilder()
				.setBaseUri("https://rahulshettyacademy.com/").addHeader("Authorization", auth).build();
		
	RequestSpecification addOrderPayload=	given().spec(addprodRequestSpecification)
		.param("productName", "qwertyTest")
		.param("productAddedBy", id)
		.param("productCategory", "fashion")
		.param("productSubCategory", "shirts")
		.param("productPrice", 11500)
		.param("productDescription", "Addias Originals")
		.param("productFor", "women")
		.multiPart("productImage",new File("C:\\Users\\silim\\OneDrive\\Pictures\\Screenshots\\Screenshot 2026-05-11 233545.png"));
		
		
		
		String addresp= addOrderPayload.when().post("api/ecom/product/add-product")
		.then().log().all().assertThat().statusCode(201).extract().response().asString();
		
		JsonPath jsonPath=ReUsableMethods.rawToSring(addresp);
		String productId=jsonPath.getString("productId");
		System.out.println("Product ID: "+productId);
		
		
		System.out.println("place order");
		//place Order
	RequestSpecification placeRequestSpecification =	new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").
			setContentType(ContentType.JSON).addHeader("Authorization", auth).build();
	
	

	OrderDetails oDetails=new OrderDetails();
	oDetails.setCountry("India");
	oDetails.setProductOrderedId(productId);
	
	Order orders=new Order();
	List<OrderDetails> orderlist=new ArrayList<OrderDetails>();
	orderlist.add(oDetails);
	orders.setOrders(orderlist);
	
	
RequestSpecification orderPayload=	  given().spec(placeRequestSpecification).body(orders);
String orderResponse= orderPayload.when().post("api/ecom/order/create-order").then().log().all().assertThat().statusCode(201).extract().response().asString();

JsonPath orderJsonPath=ReUsableMethods.rawToSring(orderResponse);

String orderId=orderJsonPath.getString("orders[0]");
System.out.println("ORder ID: "+orderId);


//get order details
RequestSpecification ordeRequestSpecification = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
.addHeader("Authorization", auth).build();

RequestSpecification orderSpecification=given().spec(ordeRequestSpecification).queryParam("id", orderId) ; 

	String getOrderResponse=  orderSpecification.when().get("api/ecom/order/get-orders-details").then().extract().response().asString();
	  JsonPath getOrderJsonPath=ReUsableMethods.rawToSring(getOrderResponse);
	 String productOrderedID=getOrderJsonPath.getString("data.productOrderedId");
	  System.out.println("Product ORdered ID "+productOrderedID);
	  Assert.assertEquals(productOrderedID, productId);
	 
	 String emailID=getOrderJsonPath.getString("data.orderBy");
	 Assert.assertEquals(emailID, "test15215@gmail.com");
	 
	 //Delete order
	 
//	 RequestSpecification deleteRequestSpecification=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader("Authorization", auth).build();
//	 RequestSpecification deleteSpec= given().spec(deleteRequestSpecification).pathParam("orderId", orderId);
//			 
//	 String deleteResponse = deleteSpec.when().delete("api/ecom/order/delete-order/{orderId}").then().extract().response().asString();
//	 System.out.println(deleteResponse);
	 
	 
	 RequestSpecification deleteProductSpecification=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader("Authorization", auth).build();

	 RequestSpecification deleteProduct= given().spec(deleteProductSpecification).pathParam("productId", productId);
	 String deleteProductResponse=deleteProduct.when().delete("/api/ecom/product/delete-product/{productId}").then().extract().response().asString();
	 
	 JsonPath deleteJsonPath=ReUsableMethods.rawToSring(deleteProductResponse);
	 String deleteMsg=deleteJsonPath.getString("message");
	 System.out.println(deleteMsg);
	 Assert.assertEquals(deleteMsg, "Product Deleted Successfully");
	
//		
	}

}
