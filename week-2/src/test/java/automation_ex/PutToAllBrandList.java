package automation_ex;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class PutToAllBrandList {
@Test
public void putAllBrandList() {
	RestAssured.given()
	.when().put("https://automationexercise.com/api/brandsList")
	.then().statusCode(200).log().all();
}
}
