package parameters;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class PathGetParticularProject {
	@Test
public void getParticularProject() {
	RestAssured.given().pathParam("projectid", "NH_PROJ_3234")
	.when().get("http://49.249.28.218:8091/project/{projectid}")
	.then().statusCode(200).log().all();
}
}
