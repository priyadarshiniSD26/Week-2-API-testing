package automation_ex;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class GetAllBrandList {
@Test
public void getAllBrandList() {
	RestAssured.given()
	.when().get("https://automationexercise.com/api/brandsList")
	.then().statusCode(200).log().all();
}
}
