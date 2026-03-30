package response_validation;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class GetSingleProject {
@Test
public void getSigleProject() {
	given().contentType(ContentType.JSON)
	.pathParam("projectId","NH_PROJ_005")
	
	.when()
	  .get("http://49.249.28.218:8091/project/{projectId}")
	  
	 .then()
	   .log().all()
       .assertThat()	
         .statusCode(200)
//         .statusLine("OK")
         .statusLine(containsString("HTTP"))
         .time(lessThan(5000L));
	
	
}

}
