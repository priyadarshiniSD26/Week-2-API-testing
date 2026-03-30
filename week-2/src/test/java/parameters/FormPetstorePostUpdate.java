package parameters;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class FormPetstorePostUpdate {
@Test
public void updatePet() {
	RestAssured.given().pathParam("petId","8791").formParam("name", "tony").formParam("status","available")
	.when().post("https://petstore.swagger.io/v2/pet/{petId}")
	.then().log().all();
}
}
