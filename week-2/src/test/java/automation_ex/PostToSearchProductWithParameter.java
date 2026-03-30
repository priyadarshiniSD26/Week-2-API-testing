package automation_ex;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class PostToSearchProductWithParameter {
@Test
public void searchProduct() {
	RestAssured.given().formParam("search_product","top")
	.when().post("https://automationexercise.com/api/searchProduct")
	.then().statusCode(200).log().all();
}
}
