package authentication_techniques;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class BasicAuth {
@Test
public void usingBasicAuth() {
	RestAssured.given().pathParam("user","admin")
	.pathParam("passwd","password123")
	.auth().basic("admin","password123")
	.log().all()
	.when().get("https://httpbin.org/basic-auth/{user}/{passwd}")
	.then()
	.log().all()
	.assertThat()
	.statusCode(200)
	.statusLine("HTTP/1.1 200 OK")
	.time(Matchers.lessThan(6000l));
}
}
