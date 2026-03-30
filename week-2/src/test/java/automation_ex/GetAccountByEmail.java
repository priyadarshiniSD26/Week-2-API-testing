package automation_ex;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class GetAccountByEmail {
@Test
public void getEmail() {
	RestAssured.given().formParam("email", "ariapd@gmail.com")
	.when().get("https://automationexercise.com/api/getUserDetailByEmail")
	.then().statusCode(200).log().all();
}
}
