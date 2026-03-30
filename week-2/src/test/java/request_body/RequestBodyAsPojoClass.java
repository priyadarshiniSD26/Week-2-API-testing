package request_body;



import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import pojo_classes.CreateProject;


public class RequestBodyAsPojoClass {
@Test
public void addProject() {
	CreateProject obj=new CreateProject();
	obj.setCreatedBy("lily");
	obj.setProjectName("poiuytrewq");
	obj.setStatus("OnGoing");
	obj.setTeamSize(0);
	
	
	RestAssured.given().contentType(ContentType.JSON)
	.body(obj)
	.when().post("http://49.249.28.218:8091/addProject")
	.then().statusCode(201).log().all();
}
}
