package automation_ex;

import io.restassured.RestAssured;

public class PostToSearchProductWithoutParameter {
public static void main(String[] args) {
	RestAssured.given()
	.when().post("https://automationexercise.com/api/searchProduct")
	.then().statusCode(200).log().all();
}
}
