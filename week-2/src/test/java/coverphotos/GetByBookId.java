package coverphotos;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class GetByBookId {
		@Test

		public void getById() {

		RestAssured.given().pathParam("idBook",3)
		.when()
		    .get("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos/books/covers/{idBook}")
		.then()
		    .log().all()
		    .assertThat()
		    .statusCode(200)
		    .statusLine("HTTP/1.1 200 OK")
		    .time(Matchers.lessThan(6000L));

		}
}
