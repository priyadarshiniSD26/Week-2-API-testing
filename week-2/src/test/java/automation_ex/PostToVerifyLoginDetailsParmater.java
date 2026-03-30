package automation_ex;

import io.restassured.RestAssured;

public class PostToVerifyLoginDetailsParmater {
public static void main(String[] args) {
RestAssured.given().formParam("email","ariapd@gmail.com").formParam("password","12345")
.when().post("https://automationexercise.com/api/verifyLogin")
.then().statusCode(200).log().all();
}
}
