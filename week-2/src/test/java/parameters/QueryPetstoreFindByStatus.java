package parameters;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class QueryPetstoreFindByStatus {
@Test
public void findByStatus() {
	RestAssured.given().queryParam("status","available")
	.when().get("https://petstore.swagger.io/v2/pet/findByStatus")
	.then().statusCode(200).log().all();
}
}
