package automation_ex;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class DeleteAccount {
@Test
public void delete() {
	RestAssured.given()
	 .formParam("email","ariapd@gmail.com")
	   .formParam("password","12345")
	.when().delete("https://automationexercise.com/api/deleteAccount")
	.then().statusCode(200).log().all();

}
}
