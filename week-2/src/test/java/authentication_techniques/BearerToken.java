package authentication_techniques;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class BearerToken {
@Test
public void bearer() {
	RestAssured.given().auth().oauth2("67890")
//	.header("Authorization", "Bearer 12345")
	.log().all()
	.when().get("https://httpbin.org/bearer")
	.then()
	.log().all()
	.assertThat()
	.statusCode(200)
	.statusLine("HTTP/1.1 200 OK")
	.time(Matchers.lessThan(6000l));
}
}
