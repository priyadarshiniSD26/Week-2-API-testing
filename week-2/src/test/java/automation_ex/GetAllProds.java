package automation_ex;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class GetAllProds {
@Test
public void get() {
	RestAssured.given()
	.when().get("https://automationexercise.com/api/productsList")
	.then().statusCode(200).log().all();
}
}
