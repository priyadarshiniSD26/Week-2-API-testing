package automation_ex;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class PostToAllProdList {
@Test
public void post_allProdList() {
	RestAssured.given()
	.when().post("https://automationexercise.com/api/productsList")
	.then().statusCode(200).log().all();
}
}
