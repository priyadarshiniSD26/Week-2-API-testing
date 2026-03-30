package automation_ex;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class PostToVerifyDetailsWithInvalidLogin {
	@Test
	public void postInvalidDetails() {
		RestAssured.given().formParam("email","qwed").formParam("password","12345")
		.when().post("https://automationexercise.com/api/verifyLogin")
		.then().statusCode(200).log().all();
	}
	
}
