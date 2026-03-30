package request_body;

import java.util.HashMap;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class RequestBodayAsHashmap {
public static void main(String[] args) {
	
	HashMap<Object,Object> map=new HashMap<Object,Object>();
	map.put("createdBy", "project_creator");
	map.put("projectName", "pj_pj_pj");
	map.put("status", "OnGoing");
	map.put("teamSize",0);
	
	//pre-condition
		RestAssured.given().contentType(ContentType.JSON)
		.body(map).log().all()		
		//http method
		.when().post("http://49.249.28.218:8091/addProject")

		//response
		.then().statusCode(201).log().all();
}
}
