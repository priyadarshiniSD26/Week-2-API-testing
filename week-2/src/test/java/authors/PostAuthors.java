package authors;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class PostAuthors {
@Test
public void postAuthors() {
	RestAssured.given().contentType(ContentType.JSON)
	.body("{\r\n"
			+ "  \"id\": 3,\r\n"
			+ "  \"idBook\": 101,\r\n"
			+ "  \"firstName\": \"slient\",\r\n"
			+ "  \"lastName\": \"voice\"\r\n"
			+ "}")
	.when()
	.post("https://fakerestapi.azurewebsites.net/api/v1/Authors")
	.then().log().all()
	.assertThat()
	 .statusCode(200)
	 .statusLine("HTTP/1.1 200 OK")
	 .time(Matchers.lessThan(5000l))
	 .body("id",Matchers.equalTo(3))
	 .body("firstName",Matchers.equalTo("slient"));
	
}
}
