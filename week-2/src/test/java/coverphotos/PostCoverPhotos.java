package coverphotos;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class PostCoverPhotos {

@Test
public void postPhotos() {

RestAssured.given()
    .contentType(ContentType.JSON)
    .body("{\r\n"
            + "  \"id\": 3,\r\n"
            + "  \"idBook\": 101,\r\n"
            + "  \"url\": \"https://openlibrary.org/books/OL7251393M/The_Secret_Agent\"\r\n"
            + "}")
.when()
    .post("https://fakerestapi.azurewebsites.net/api/v1/CoverPhotos")
.then()
    .log().all()
    .assertThat()
    .statusCode(200)
    .statusLine("HTTP/1.1 200 OK")
    .time(Matchers.lessThan(6000L));

}
}