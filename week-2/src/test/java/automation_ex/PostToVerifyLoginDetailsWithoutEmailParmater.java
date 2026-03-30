package automation_ex;

import io.restassured.RestAssured;

public class PostToVerifyLoginDetailsWithoutEmailParmater {
	public static void main(String[] args) {
		RestAssured.given().formParam("password","12345")
		.when().post("https://automationexercise.com/api/verifyLogin")
		.then().statusCode(200).log().all();
}
}