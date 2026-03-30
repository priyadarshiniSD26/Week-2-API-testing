package response_validation;


import static org.hamcrest.Matchers.*;


import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class UpdateProject {
	@Test
	public void updateProject() {
		given()
		.pathParam("projectId","NH_PROJ_328")
		.contentType(ContentType.JSON)
		.body("{\r\n"
				+ "  \"createdBy\": \"lily\",\r\n"
				+ "  \"projectName\": \"proj_change\",\r\n"
				+ "  \"status\": \"OnGoing\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}")
		
		
		
		
		.when()
		.patch("http://49.249.28.218:8091/project/{projectId}")
		
		
		
		
		
		.then()
		.log().all()
		.assertThat()
		.statusCode(200)
		.header("Content-Type", containsString("json"))
		.statusLine(containsString("HTTP"))
		.time(lessThan(5000L))
		.body("createdBy",equalTo("lily"))
		.header("Server", notNullValue())
		.header("Content-Length", greaterThan(100))
		.header("Connection", "keep-alive");
		
	}

}