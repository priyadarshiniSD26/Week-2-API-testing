package response_validation;

import static org.hamcrest.Matchers.*;


import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class DeleteProject {
	@Test
	public void deleteProject() {
		given()
		.pathParam("projectId","NH_PROJ_001")
		
		
		
		
		.when()
		.delete("http://49.249.28.218:8091/project/{projectId}")
		
		
		
		.then()
		.log().all()
		.assertThat()
		.statusCode(204)
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000L));
		
		
		
		
		
		
	}


}
