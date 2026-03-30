package response_validation;

import static org.hamcrest.Matchers.*;


import org.testng.annotations.Test;


import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class PostProject {
@Test
public void add() {
	given()
	  .contentType(ContentType.JSON)
	  .body("{\r\n"
	  		+ "  \"createdBy\": \"lily\",\r\n"
	  		+ "  \"projectName\": \"proooject\",\r\n"
	  		+ "  \"status\": \"OnGoing\",\r\n"
	  		+ "  \"teamSize\": 0\r\n"
	  		+ "}")
	 .when().post("http://49.249.28.218:8091/addProject")
	 .then().log().all()
	 .assertThat()
       .statusCode(201)
       .contentType(ContentType.JSON)
       .statusLine(containsString("HTTP/1.1 201 "))
       .time(lessThan(5000L))
       //body
       .body("createdBy", equalTo("lily"))
       .body("projectName", containsString("pro"))
       .body("projectId",notNullValue())
	   .body("teamSize", nullValue());
	  
      
}
}
