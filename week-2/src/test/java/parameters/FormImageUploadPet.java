package parameters;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class FormImageUploadPet {
@Test
public void uploadImage() {
	RestAssured.given().pathParam("petId", "8791")
	.multiPart("additionalMetadata","lab_dog_image")
	//or file path from local-"C:\Users\priya\Downloads\lab.jpg" works
	.multiPart("file","https://cdn.pixabay.com/photo/2016/02/19/15/46/labrador-retriever-1210559_1280.jpg")
	.when().post("https://petstore.swagger.io/v2/pet/{petId}/uploadImage")
	.then().log().all();
}
}
