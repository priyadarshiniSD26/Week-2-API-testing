package request_body;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class RequestBodyAsMethod {
public static void main(String[] args) {
	//pre-condition
	RestAssured.given().contentType(ContentType.JSON)
	.body(ProjectCreator.createProjectMethod())
	.when().post("http://49.249.28.218:8091/addProject")
	.then().statusCode(201).log().all();
}
}
