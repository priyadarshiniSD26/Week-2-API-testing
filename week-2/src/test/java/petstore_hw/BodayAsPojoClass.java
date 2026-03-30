package petstore_hw;

import java.util.ArrayList;
import java.util.List;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import pojo_class.PojoClassPetstore;


public class BodayAsPojoClass {

	@Test
	public void createPet() {

		RestAssured.baseURI = "https://petstore.swagger.io/v2";

		PojoClassPetstore pet = new PojoClassPetstore();

		pet.setId(0);
		pet.setName("doggie");
		pet.setStatus("available");

		PojoClassPetstore.Category category = pet.new Category();
		category.setId(1);
		category.setName("Dogs");

		pet.setCategory(category);

		List<String> photoUrls = new ArrayList<>();
		photoUrls.add("string");

		pet.setPhotoUrls(photoUrls);

		PojoClassPetstore.Tag tag = pet.new Tag();
		tag.setId(1);
		tag.setName("cute");

		List<PojoClassPetstore.Tag> tags = new ArrayList<>();
		tags.add(tag);

		pet.setTags(tags);

		RestAssured.given().contentType(ContentType.JSON).body(pet)

				.when().post("/pet")

				.then().log().all()
				.statusCode(200)
				.statusLine(Matchers.containsString("HTTP/1.1 200 OK"))
				.time(Matchers.lessThan(10000L))
				.contentType(ContentType.JSON)
				.header("Connection","keep-alive")
				.body("name", Matchers.equalTo("doggie"));
	}
}
