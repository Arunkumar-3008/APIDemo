import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;

import Pojo.LoginRequest;
import Pojo.LoginResponse;
import Pojo.OderDetail;
import Pojo.orders;

public class EcommerceAPITest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LoginRequest loginrequest = new LoginRequest();
		loginrequest.setUserEmail("aruntendulkar3008@gmail.com");
		loginrequest.setUserPassword("Arun@1998");
		
		RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").setContentType(ContentType.JSON).build();
		
		RequestSpecification reqLogin =given().log().all().spec(req).body(loginrequest);
		LoginResponse loginresponse = reqLogin.when().post("/api/ecom/auth/login").then().log().all().extract().response().as(LoginResponse.class);
		System.out.println(loginresponse.getToken());
		String token = loginresponse.getToken();
		System.out.println(loginresponse.getUserId());
		String UserId=loginresponse.getUserId();
		
		//Add Product
		//to bypass the ssl certifications we can pass relaxedHTTPSvalidation method after given-to overcome the ssl certifications
		
		RequestSpecification addProductBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
												.addHeader("Authorization",token).build();
		
		RequestSpecification addProductReq=given().log().all().spec(addProductBaseReq).param("productName", "Luffy-hoddie").param("productAddedBy",UserId)
		.param("productCategory","fashion").param("productSubCategory","Hoddie").param("productPrice","1500")
		.param("productDescription","Luffy Hoodie").param("productFor","Men")
		.multiPart("productImage",new File("C:\\Users\\Udhayarekha.s\\Downloads\\653fadb84716d85d7b4beff0-sybnwnwm-unisex-one-piece-hoodie-luffy.jpg"));
		String addProductResponse =addProductReq.when().post("/api/ecom/product/add-product")
		.then().log().all().extract().response().asString();
		
		JsonPath jp = new JsonPath(addProductResponse);
		String productId = jp.getString("productId");
		String message =jp.getString("message");
		System.out.println(message);
		System.out.println(productId);
		
		
		//place order
		
		RequestSpecification placeOrderBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("Authorization",token).setContentType(ContentType.JSON).build();
		
		OderDetail od = new OderDetail();
		od.setCountry("India");
		od.setProductOrderedId(productId);
		List<OderDetail> odlist = new ArrayList<OderDetail>();
		odlist.add(od);
		orders oders = new orders();
		oders.setOrders(odlist);
		
		RequestSpecification createOrderReq=given().log().all().spec(placeOrderBaseReq).body(oders);
		String responseOrder=createOrderReq.when().post("/api/ecom/order/create-order").then().log().all().extract().response().asString();
		System.out.println(responseOrder);
		JsonPath js = new JsonPath(responseOrder);
		String Order_Id = js.getString("orders[0]");
		System.out.println(Order_Id);
		
		//get order 
		RequestSpecification getOrderBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("Authorization",token).build();
		
		RequestSpecification getOrderReq = given().log().all().spec(getOrderBaseReq).queryParam("id",Order_Id);
		String getresponseOrder = getOrderReq.when().get("/api/ecom/order/get-orders-details").then().log().all().extract().response().asString();
		System.out.println(getresponseOrder);
		
		//delete order
		RequestSpecification deleteProductBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("Authorization",token).build();
		RequestSpecification deleteProductReq=given().log().all().spec(deleteProductBaseReq).pathParam("productId",productId);
		String deleteResponse = deleteProductReq.when().delete("/api/ecom/product/delete-product/{productId}").then().log().all().extract().response().asString();
		System.out.println(deleteResponse);
		JsonPath jp1 = new JsonPath(deleteResponse);
		Assert.assertEquals("Product Deleted Successfully",jp1.get("message"));
		//delete order
		RequestSpecification deleteOrderBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("Authorization",token).build();
		RequestSpecification deleteOrderReq=given().log().all().spec(deleteOrderBaseReq).pathParam("Order_Id",Order_Id);
		String deleteOrderResponse = deleteOrderReq.when().delete("/api/ecom/order/delete-order/{Order_Id}").then().log().all().extract().response().asString();
		System.out.println(deleteOrderResponse);
		JsonPath jp2 = new JsonPath(deleteOrderResponse);
		Assert.assertEquals("Orders Deleted Successfully",jp2.get("message"));

	}

}
