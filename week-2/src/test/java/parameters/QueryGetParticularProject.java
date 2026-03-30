package parameters;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class QueryGetParticularProject {
@Test
public void searchProject() {
	RestAssured.given().queryParam("projectId","NH_PROJ_003")
	.when().post("http://49.249.28.218:8091/project")
	.then().statusCode(200).log().all();
}
}
