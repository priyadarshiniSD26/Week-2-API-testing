package automation_ex;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class DeleteToVerifyLogin {
@Test
public void deleteVerify() {
	RestAssured.given()
	.when().delete(" https://automationexercise.com/api/verifyLogin")
	.then().statusCode(200).log().all();
}
}
